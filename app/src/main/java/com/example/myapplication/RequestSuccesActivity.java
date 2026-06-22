package com.example.myapplication;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class RequestSuccesActivity extends AppCompatActivity {

    private MaterialButton btnRequestBaru;
    private MaterialButton btnLaporan;
    private MaterialButton btnKembalikaryawan;

    private View bottomSheet;
    private View scrim;

    private TextView tvRequestId;
    private TextView tvTotalItem;
    private TextView tvTotalQty;
    private TextView tvStatus;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_succes);

        tvRequestId = findViewById(R.id.tvRequestId);
        tvTotalItem = findViewById(R.id.tvTotalItem);
        tvTotalQty = findViewById(R.id.tvTotalQty);
        tvStatus = findViewById(R.id.tvStatus);

        String kodeRequest =
                getIntent().getStringExtra("kode_request");

        int totalItem =
                getIntent().getIntExtra(
                        "total_item",
                        0
                );

        int totalQty =
                getIntent().getIntExtra(
                        "total_qty",
                        0
                );

        String status =
                getIntent().getStringExtra(
                        "status"
                );

        tvRequestId.setText(kodeRequest);
        tvTotalItem.setText(totalItem + " Barang");
        tvTotalQty.setText(totalQty + " pcs");
        tvStatus.setText(status);

        // INIT VIEW
        btnRequestBaru = findViewById(R.id.btnRequestBaru);
        btnLaporan = findViewById(R.id.btnLaporan);
        btnKembalikaryawan = findViewById(R.id.btnKembalikaryawan);
        MaterialButton btnKabarWA = findViewById(R.id.btnKabarWA);

        tvTotalItem =
                findViewById(R.id.tvTotalItem);

        tvTotalQty =
                findViewById(R.id.tvTotalQty);

        tvStatus =
                findViewById(R.id.tvStatus);

        bottomSheet = findViewById(R.id.bottomSheet);
        scrim = findViewById(R.id.scrim);

        // URGENT WA BUTTON LOGIC
        if (kodeRequest != null && kodeRequest.startsWith("URGENT_")) {
            btnKabarWA.setVisibility(View.VISIBLE);
            // Hapus margin atas dari btnKembalikaryawan agar rapi karena ada btnKabarWA
            ((android.view.ViewGroup.MarginLayoutParams) btnKembalikaryawan.getLayoutParams()).topMargin = 20;

            btnKabarWA.setOnClickListener(v -> {
                try {
                    String message = "🚨 *[URGENT]* Ada pengajuan barang mendesak baru dengan kode *" + kodeRequest + "*. Mohon segera buka aplikasi inventaris untuk memproses pesanan ini.";
                    
                    Intent waIntent = new Intent(Intent.ACTION_SEND);
                    waIntent.setType("text/plain");
                    waIntent.setPackage("com.whatsapp");
                    waIntent.putExtra(Intent.EXTRA_TEXT, message);
                    
                    startActivity(waIntent);
                } catch (Exception e) {
                    android.widget.Toast.makeText(this, "WhatsApp tidak dapat dibuka. Pastikan sudah terinstal.", android.widget.Toast.LENGTH_LONG).show();
                }
            });
        }

        // ANIMASI
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.buttom_sheet_up);
        bottomSheet.startAnimation(slideUp);

        // REQUEST BARU
        btnRequestBaru.setOnClickListener(v -> {
            Intent intent = new Intent(this, PengajuanBarangActivity.class);
            startActivity(intent);
            finish();
        });

        // RIWAYAT
        btnLaporan.setOnClickListener(v -> {
            Intent intent = new Intent(this, LaporanInventoryActivity.class);
            startActivity(intent);
            finish();
        });

        // KEMBALI DASHBOARD
        btnKembalikaryawan.setOnClickListener(v -> {
            Intent intent = new Intent(this, DashboardKaryawanActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        // CLOSE SCRIM
        scrim.setOnClickListener(v -> finish());
    }
}