package com.example.myapplication;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;
import com.google.android.material.button.MaterialButton;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TerimaBarangActivity extends AppCompatActivity {

    // ── Request codes ─────────────────────────────────────────────────────────
    private static final int REQUEST_CAMERA_PERMISSION = 101;
    private static final int REQUEST_TAKE_PHOTO        = 102;

    // ── Views ─────────────────────────────────────────────────────────────────
    ImageView      btnBack;
    EditText       etTanggal, etPenerima, etCatatan, etJumlah;
    MaterialButton btnSimpan;
    CheckBox       checkQty, checkKualitas;
    TextView       tvVendor, tvNamaBarang, tvTargetJumlah, tvTanggalPesan;

    // Foto bukti views
    LinearLayout layoutFotoBukti, layoutPreviewFoto;
    TextView     tvJumlahFoto;
    FrameLayout  frameFoto1, frameFoto2, frameFoto3;
    ImageView    imgFoto1, imgFoto2, imgFoto3;
    ImageView    btnHapusFoto1, btnHapusFoto2, btnHapusFoto3;

    // ── State ─────────────────────────────────────────────────────────────────
    String idRequest;

    /** Daftar URI foto yang sudah diambil (maks. 3) */
    private final List<Uri>    fotoUriList    = new ArrayList<>();
    private final List<ImageView> imgFotoViews   = new ArrayList<>();
    private final List<FrameLayout> frameFotoViews = new ArrayList<>();

    /** URI file kamera saat ini (untuk menangkap hasil foto) */
    private Uri currentPhotoUri;

    // ─────────────────────────────────────────────────────────────────────────
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terima_barang);

        // ── Ambil data dari intent ────────────────────────────────────────────
        idRequest = getIntent().getStringExtra("id_request");

        String vendor         = getIntent().getStringExtra("vendor");
        String namaBarang     = getIntent().getStringExtra("nama_barang");
        String jumlahPesanan  = getIntent().getStringExtra("jumlah");
        String tanggalPesan   = getIntent().getStringExtra("tanggal_pesan");
        String tipe           = getIntent().getStringExtra("tipe");
        String username       = getIntent().getStringExtra("username");

        Log.d("ID_REQUEST", "idRequest = " + idRequest);

        // ── Bind views ───────────────────────────────────────────────────────
        btnBack          = findViewById(R.id.btnBack);
        etTanggal        = findViewById(R.id.etTanggal);
        etPenerima       = findViewById(R.id.etPenerima);
        etCatatan        = findViewById(R.id.etCatatan);
        etJumlah         = findViewById(R.id.etJumlah);
        btnSimpan        = findViewById(R.id.btnSimpan);
        checkQty         = findViewById(R.id.checkQty);
        checkKualitas    = findViewById(R.id.checkKualitas);
        tvVendor         = findViewById(R.id.tvVendor);
        tvNamaBarang     = findViewById(R.id.tvNamaBarang);
        tvTargetJumlah   = findViewById(R.id.tvTargetJumlah);
        tvTanggalPesan   = findViewById(R.id.tvTanggalPesan);

        // Foto bukti
        layoutFotoBukti  = findViewById(R.id.layoutFotoBukti);
        layoutPreviewFoto= findViewById(R.id.layoutPreviewFoto);
        tvJumlahFoto     = findViewById(R.id.tvJumlahFoto);
        frameFoto1       = findViewById(R.id.frameFoto1);
        frameFoto2       = findViewById(R.id.frameFoto2);
        frameFoto3       = findViewById(R.id.frameFoto3);
        imgFoto1         = findViewById(R.id.imgFoto1);
        imgFoto2         = findViewById(R.id.imgFoto2);
        imgFoto3         = findViewById(R.id.imgFoto3);
        btnHapusFoto1    = findViewById(R.id.btnHapusFoto1);
        btnHapusFoto2    = findViewById(R.id.btnHapusFoto2);
        btnHapusFoto3    = findViewById(R.id.btnHapusFoto3);

        // Isi list helper untuk looping foto
        imgFotoViews.add(imgFoto1);
        imgFotoViews.add(imgFoto2);
        imgFotoViews.add(imgFoto3);
        frameFotoViews.add(frameFoto1);
        frameFotoViews.add(frameFoto2);
        frameFotoViews.add(frameFoto3);

        // ── Isi label sesuai tipe ────────────────────────────────────────────
        if (tipe != null && tipe.equals("pengeluaran")) {
            tvVendor.setText("Pemohon : " + username);
            tvTargetJumlah.setText("Jumlah Permintaan : " + jumlahPesanan);
            tvTanggalPesan.setText("");
            btnSimpan.setText("Simpan & Konfirmasi");
        } else {
            tvVendor.setText("Vendor : " + vendor);
            tvTargetJumlah.setText("Jumlah Pesanan : " + jumlahPesanan);
            tvTanggalPesan.setText("Tanggal Pesan : " + tanggalPesan);
        }

        tvNamaBarang.setText("Barang : " + namaBarang);

        // ── Listeners ────────────────────────────────────────────────────────
        btnBack.setOnClickListener(v -> finish());
        etTanggal.setOnClickListener(v -> showDatePicker());
        btnSimpan.setOnClickListener(v -> simpanData());

        // Tombol ambil foto
        layoutFotoBukti.setOnClickListener(v -> bukaBuktiKamera());

        // Tombol hapus foto
        btnHapusFoto1.setOnClickListener(v -> hapusFoto(0));
        btnHapusFoto2.setOnClickListener(v -> hapusFoto(1));
        btnHapusFoto3.setOnClickListener(v -> hapusFoto(2));
    }

    // ─── Kamera ──────────────────────────────────────────────────────────────

    private void bukaBuktiKamera() {
        if (fotoUriList.size() >= 3) {
            Toast.makeText(this, "Maksimal 3 foto telah tercapai", Toast.LENGTH_SHORT).show();
            return;
        }

        // Cek izin kamera
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    REQUEST_CAMERA_PERMISSION
            );
            return;
        }

        ambilFoto();
    }

    private void ambilFoto() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

        // Buat file sementara untuk menyimpan foto beresolusi penuh
        File photoFile = null;
        try {
            photoFile = buatFileFoto();
        } catch (IOException ex) {
            Log.e("KAMERA", "Gagal membuat file foto: " + ex.getMessage());
            Toast.makeText(this, "Gagal menyiapkan kamera", Toast.LENGTH_SHORT).show();
            return;
        }

        if (photoFile != null) {
            currentPhotoUri = FileProvider.getUriForFile(
                    this,
                    getApplicationContext().getPackageName() + ".provider",
                    photoFile
            );
            takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, currentPhotoUri);

            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(takePictureIntent, REQUEST_TAKE_PHOTO);
            } else {
                Toast.makeText(this, "Tidak ada aplikasi kamera yang tersedia", Toast.LENGTH_SHORT).show();
            }
        }
    }

    /** Buat file .jpg sementara di direktori eksternal */
    private File buatFileFoto() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
                .format(new Date());
        String namaFile  = "FOTO_BUKTI_" + timeStamp;
        File   storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return File.createTempFile(namaFile, ".jpg", storageDir);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_TAKE_PHOTO && resultCode == RESULT_OK) {
            if (currentPhotoUri != null) {
                // Tambahkan URI ke daftar
                fotoUriList.add(currentPhotoUri);
                tampilkanFoto();
                currentPhotoUri = null;
            }
        }
    }

    /** Tampilkan semua foto yang sudah diambil ke UI */
    private void tampilkanFoto() {
        int jumlah = fotoUriList.size();

        // Tampilkan container preview
        layoutPreviewFoto.setVisibility(jumlah > 0 ? View.VISIBLE : View.GONE);

        // Update setiap slot foto
        for (int i = 0; i < 3; i++) {
            if (i < jumlah) {
                frameFotoViews.get(i).setVisibility(View.VISIBLE);
                imgFotoViews.get(i).setImageURI(fotoUriList.get(i));
            } else {
                frameFotoViews.get(i).setVisibility(View.GONE);
            }
        }

        // Update teks counter
        if (jumlah == 0) {
            tvJumlahFoto.setText("Klik untuk scan bukti barang (Maks. 3)");
        } else if (jumlah >= 3) {
            tvJumlahFoto.setText("✅ " + jumlah + "/3 scan · Sudah penuh");
        } else {
            tvJumlahFoto.setText("✅ " + jumlah + "/3 scan diambil");
        }
    }

    /** Hapus foto pada index tertentu */
    private void hapusFoto(int index) {
        if (index < fotoUriList.size()) {
            fotoUriList.remove(index);
            tampilkanFoto();
            Toast.makeText(this, "Scan dibatalkan/dihapus", Toast.LENGTH_SHORT).show();
        }
    }

    // ─── Izin kamera ─────────────────────────────────────────────────────────
    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                ambilFoto();
            } else {
                Toast.makeText(
                        this,
                        "Izin kamera diperlukan untuk mengambil foto bukti",
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }

    // ─── Simpan data ─────────────────────────────────────────────────────────
    private void simpanData() {

        String tanggal  = etTanggal.getText().toString().trim();
        String penerima = etPenerima.getText().toString().trim();
        String jumlah   = etJumlah.getText().toString().trim();
        String catatan  = etCatatan.getText().toString().trim();

        ApiService api = ApiClient.getClient().create(ApiService.class);
        String tipe    = getIntent().getStringExtra("tipe");

        if (tipe != null && tipe.equals("pengeluaran")) {
            String idBarang  = getIntent().getStringExtra("id_barang");
            String username  = getIntent().getStringExtra("username");
            String namaBarang= getIntent().getStringExtra("nama_barang");

            api.simpanPengeluaran(
                    idRequest,
                    idBarang,
                    jumlah,
                    catatan
            ).enqueue(new Callback<DefaultResponse>() {
                @Override
                public void onResponse(Call<DefaultResponse> call, Response<DefaultResponse> response) {
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                        Toast.makeText(TerimaBarangActivity.this, "Berhasil disimpan", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(TerimaBarangActivity.this, BerhasilPengeluaranActivity.class);
                        intent.putExtra("nama_barang", namaBarang);
                        intent.putExtra("jumlah", jumlah);
                        intent.putExtra("username", username);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(TerimaBarangActivity.this, "Gagal simpan", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<DefaultResponse> call, Throwable t) {
                    Toast.makeText(TerimaBarangActivity.this, t.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        } else {
            api.simpanPenerimaan(
                    idRequest,
                    tanggal,
                    penerima,
                    jumlah,
                    catatan
            ).enqueue(new Callback<DefaultResponse>() {

                @Override
                public void onResponse(Call<DefaultResponse> call,
                                       Response<DefaultResponse> response) {

                    if (response.isSuccessful()
                            && response.body() != null
                            && response.body().isSuccess()) {

                        Toast.makeText(
                                TerimaBarangActivity.this,
                                "Berhasil disimpan",
                                Toast.LENGTH_SHORT
                        ).show();

                        Intent intent =
                                new Intent(
                                        TerimaBarangActivity.this,
                                        DetailPesananSelesaiActivity.class
                                );

                        intent.putExtra("id_request",  idRequest);
                        intent.putExtra("tanggal",     tanggal);
                        intent.putExtra("penerima",    penerima);
                        intent.putExtra("jumlah",      jumlah);
                        intent.putExtra("catatan",     catatan);
                        intent.putExtra("jumlah_foto", fotoUriList.size());
                        for (int i = 0; i < fotoUriList.size(); i++) {
                            intent.putExtra("foto_" + i, fotoUriList.get(i).toString());
                        }
                        intent.putExtra("vendor", getIntent().getStringExtra("vendor"));
                        intent.putExtra("nama_barang", getIntent().getStringExtra("nama_barang"));
                        intent.putExtra("jumlah_pesanan", getIntent().getStringExtra("jumlah"));
                        intent.putExtra("tanggal_pesan", getIntent().getStringExtra("tanggal_pesan"));

                        startActivity(intent);
                        finish();

                    } else {

                        Toast.makeText(
                                TerimaBarangActivity.this,
                                "Gagal simpan",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }

                @Override
                public void onFailure(Call<DefaultResponse> call,
                                      Throwable t) {

                    Log.e("TERIMA_BARANG", t.toString());

                    Toast.makeText(
                            TerimaBarangActivity.this,
                            t.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                }
            });
        }
    }

    // ─── Date Picker ─────────────────────────────────────────────────────────
    private void showDatePicker() {

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {

                    Calendar selectedDate = Calendar.getInstance();
                    selectedDate.set(year, month, dayOfMonth);

                    String formattedDate = new SimpleDateFormat(
                            "yyyy-MM-dd",
                            Locale.getDefault()
                    ).format(selectedDate.getTime());

                    etTanggal.setText(formattedDate);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.show();
    }
}