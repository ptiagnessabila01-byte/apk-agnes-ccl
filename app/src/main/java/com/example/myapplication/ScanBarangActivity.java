package com.example.myapplication;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;
import com.example.myapplication.data.Pesanan;
import com.example.myapplication.data.ScanPesananResponse;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * ScanBarangActivity — Halaman scanner QR Code untuk konfirmasi penerimaan pesanan.
 *
 * Alur:
 * 1. Buka kamera via ZXing DecoratedBarcodeView
 * 2. Scan QR Code → hasil = kode_pesanan (mis. "PO-001")
 * 3. Panggil API GET scan_terima_pesanan.php?kode=PO-001
 * 4. Tampilkan dialog konfirmasi dengan detail pesanan
 * 5. Petugas klik "Konfirmasi" → POST ke scan_terima_pesanan.php
 * 6. Status pesanan berubah ke "Selesai" → kirim RESULT_OK ke ProsesPesananActivity
 */
public class ScanBarangActivity extends AppCompatActivity {

    private static final String TAG             = "SCAN_BARANG";
    private static final int    REQUEST_CAMERA  = 201;

    private DecoratedBarcodeView barcodeView;
    private EditText             etKodeManual;
    private MaterialButton       btnCariKode;
    private ImageView            btnBack;

    /** Kunci agar dialog tidak muncul berulang saat kamera terus mendeteksi  */
    private boolean isProcessing = false;

    // ─────────────────────────────────────────────────────────────────────────
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan_barang);

        barcodeView  = findViewById(R.id.barcodeView);
        etKodeManual = findViewById(R.id.etKodeManual);
        btnCariKode  = findViewById(R.id.btnCarikode);
        btnBack      = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        // Cari manual dengan tombol Cari atau keyboard "Search"
        btnCariKode.setOnClickListener(v -> cariKodeManual());
        etKodeManual.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH
                    || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                cariKodeManual();
                return true;
            }
            return false;
        });

        // Minta izin kamera
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            mulaiScanner();
        } else {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    REQUEST_CAMERA
            );
        }
    }

    // ─── Izin kamera ─────────────────────────────────────────────────────────
    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_CAMERA) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                mulaiScanner();
            } else {
                Toast.makeText(
                        this,
                        "Izin kamera diperlukan untuk scan QR code",
                        Toast.LENGTH_LONG
                ).show();
                // Tetap bisa pakai input manual
            }
        }
    }

    // ─── Inisialisasi ZXing scanner ──────────────────────────────────────────
    private void mulaiScanner() {
        barcodeView.decodeContinuous(new BarcodeCallback() {
            @Override
            public void barcodeResult(BarcodeResult result) {
                if (result == null || result.getText() == null) return;
                if (isProcessing) return;

                String kode = result.getText().trim();
                Log.d(TAG, "QR discan: " + kode);

                isProcessing = true;
                barcodeView.pause(); // Hentikan scan sementara

                cekPesanan(kode);
            }

            @Override
            public void possibleResultPoints(List possiblePoints) {
                // Tidak digunakan
            }
        });
    }

    // ─── Input kode manual ───────────────────────────────────────────────────
    private void cariKodeManual() {
        String kode = etKodeManual.getText().toString().trim();
        if (kode.isEmpty()) {
            etKodeManual.setError("Kode tidak boleh kosong");
            return;
        }
        if (isProcessing) return;
        isProcessing = true;
        barcodeView.pause();
        cekPesanan(kode);
    }

    // ─── Panggil API: cek pesanan via kode ───────────────────────────────────
    private void cekPesanan(String kode) {
        ApiService api = ApiClient.getClient().create(ApiService.class);

        api.cekScanPesanan(kode).enqueue(new Callback<ScanPesananResponse>() {

            @Override
            public void onResponse(
                    Call<ScanPesananResponse> call,
                    Response<ScanPesananResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    ScanPesananResponse body = response.body();

                    if (body.isStatus() && body.getData() != null) {
                        // Pesanan ditemukan dan belum diterima → tampilkan konfirmasi
                        tampilkanDialogKonfirmasi(kode, body.getData());
                    } else {
                        // Pesanan tidak ditemukan atau sudah diterima
                        tampilkanPesan(
                                body.getMessage() != null
                                        ? body.getMessage()
                                        : "Pesanan tidak ditemukan"
                        );
                        resetScanner();
                    }

                } else {
                    tampilkanPesan("Gagal menghubungi server. Periksa koneksi.");
                    resetScanner();
                }
            }

            @Override
            public void onFailure(
                    Call<ScanPesananResponse> call,
                    Throwable t) {

                Log.e(TAG, "cekPesanan error: " + t.getMessage());
                tampilkanPesan("Error: " + t.getMessage());
                resetScanner();
            }
        });
    }

    // ─── Dialog konfirmasi penerimaan ────────────────────────────────────────
    private void tampilkanDialogKonfirmasi(String kode, Pesanan pesanan) {
        // Bangun pesan detail yang informatif
        String detail = "📦  Vendor       : " + pesanan.getVendor()      + "\n"
                      + "🏷️  Barang       : " + pesanan.getNama_barang() + "\n"
                      + "📊  Jumlah       : " + pesanan.getJumlah()       + "\n"
                      + "📅  Tgl Pesan    : " + pesanan.getTanggal_pesan()+ "\n"
                      + "🔖  Kode Pesanan : " + kode;

        runOnUiThread(() ->
            new MaterialAlertDialogBuilder(this)
                .setTitle("✅  Konfirmasi Penerimaan")
                .setMessage(detail)
                .setIcon(android.R.drawable.ic_dialog_info)
                .setCancelable(false)
                .setPositiveButton("Terima Barang", (dialog, which) -> {
                    dialog.dismiss();
                    konfirmasiPenerimaan(kode);
                })
                .setNegativeButton("Batal", (dialog, which) -> {
                    dialog.dismiss();
                    resetScanner();
                })
                .show()
        );
    }

    // ─── Panggil API: konfirmasi penerimaan ──────────────────────────────────
    private void konfirmasiPenerimaan(String kode) {
        ApiService api = ApiClient.getClient().create(ApiService.class);

        api.konfirmasiScanPesanan(
                kode,
                "Petugas Gudang",
                "Diterima via Scan QR"
        ).enqueue(new Callback<DefaultResponse>() {

            @Override
            public void onResponse(
                    Call<DefaultResponse> call,
                    Response<DefaultResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().isSuccess()) {

                    Toast.makeText(
                            ScanBarangActivity.this,
                            "✅ Pesanan " + kode + " berhasil diterima!",
                            Toast.LENGTH_LONG
                    ).show();

                    // Kirim sinyal ke ProsesPesananActivity agar refresh list
                    setResult(RESULT_OK);
                    finish();

                } else {
                    String msg = (response.body() != null && response.body().getMessage() != null)
                            ? response.body().getMessage()
                            : "Gagal mengkonfirmasi penerimaan";

                    tampilkanPesan(msg);
                    resetScanner();
                }
            }

            @Override
            public void onFailure(
                    Call<DefaultResponse> call,
                    Throwable t) {

                Log.e(TAG, "konfirmasi error: " + t.getMessage());
                tampilkanPesan("Error: " + t.getMessage());
                resetScanner();
            }
        });
    }

    // ─── Helper ──────────────────────────────────────────────────────────────

    private void tampilkanPesan(String pesan) {
        runOnUiThread(() ->
            Toast.makeText(this, pesan, Toast.LENGTH_LONG).show()
        );
    }

    /** Reset state agar scanner bisa digunakan kembali */
    private void resetScanner() {
        runOnUiThread(() -> {
            isProcessing = false;
            barcodeView.resume();
            etKodeManual.setText("");
        });
    }

    // ─── Lifecycle ZXing ─────────────────────────────────────────────────────
    @Override
    protected void onResume() {
        super.onResume();
        barcodeView.resume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        barcodeView.pause();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return barcodeView.onKeyDown(keyCode, event)
                || super.onKeyDown(keyCode, event);
    }
}
