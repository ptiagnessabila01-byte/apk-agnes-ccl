package com.example.myapplication;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class PesananBerhasilActivity extends AppCompatActivity {

    ImageView btnBack, btnCopy;
    Button btnDashboard, btnDaftar;
    TextView tvReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesanan_berhasil);

        btnBack = findViewById(R.id.btnBack);
        btnCopy = findViewById(R.id.btnCopy);
        btnDashboard = findViewById(R.id.btnDashboard);
        btnDaftar = findViewById(R.id.btnDaftar);
        tvReference = findViewById(R.id.tvReference);

        btnBack.setOnClickListener(v -> finish());

        btnCopy.setOnClickListener(v -> {
            String reference = tvReference.getText().toString();

            ClipboardManager clipboard =
                    (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);

            ClipData clip = ClipData.newPlainText(
                    "Reference Number",
                    reference
            );

            clipboard.setPrimaryClip(clip);

            Toast.makeText(
                    this,
                    "Nomor referensi disalin",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnDashboard.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("USER", MODE_PRIVATE);
            String role = sp.getString("role", "");

            Intent intentDashboard;
            if ("admin".equals(role)) {
                intentDashboard = new Intent(PesananBerhasilActivity.this, DashboardAdminActivity.class);
            } else if ("gudang".equals(role)) {
                intentDashboard = new Intent(PesananBerhasilActivity.this, DashboardGudangActivity.class);
            } else if ("karyawan".equals(role)) {
                intentDashboard = new Intent(PesananBerhasilActivity.this, DashboardKaryawanActivity.class);
            } else {
                intentDashboard = new Intent(PesananBerhasilActivity.this, LoginActivity.class);
            }
            intentDashboard.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intentDashboard);
            finish();
        });

        btnDaftar.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            PesananBerhasilActivity.this,
                            DaftarPesananActivity.class
                    )
            );

            finish();
        });

        String action = getIntent().getStringExtra("action");
        if ("whatsapp".equals(action)) {
            bukaWhatsApp();
        } else if ("email".equals(action)) {
            bukaEmail();
        }
    }

    private void bukaWhatsApp() {
        String waVendor = getIntent().getStringExtra("waVendor");
        String pesanText = getIntent().getStringExtra("pesanText");
        if (waVendor == null || pesanText == null) return;

        String formattedWa = waVendor.trim().replaceAll("[^0-9]", "");
        if (formattedWa.startsWith("0")) {
            formattedWa = "62" + formattedWa.substring(1);
        }

        try {
            String url = "https://api.whatsapp.com/send?phone=" + formattedWa + "&text=" + java.net.URLEncoder.encode(pesanText, "UTF-8");
            Intent intentWA = new Intent(Intent.ACTION_VIEW);
            intentWA.setData(android.net.Uri.parse(url));
            startActivity(intentWA);
        } catch (Exception e) {
            Toast.makeText(this, "Gagal membuka WhatsApp", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void bukaEmail() {
        String emailVendor = getIntent().getStringExtra("emailVendor");
        String pesanText = getIntent().getStringExtra("pesanText");
        if (emailVendor == null || pesanText == null) return;
        try {
            Intent intentEmail = new Intent(Intent.ACTION_SENDTO);
            intentEmail.setData(android.net.Uri.parse("mailto:")); // only email apps should handle this
            intentEmail.putExtra(Intent.EXTRA_EMAIL, new String[]{emailVendor});
            intentEmail.putExtra(Intent.EXTRA_SUBJECT, "Pesanan Baru");
            intentEmail.putExtra(Intent.EXTRA_TEXT, pesanText);
            startActivity(intentEmail);
        } catch (Exception e) {
            Toast.makeText(this, "Tidak ada aplikasi Email yang ditemukan", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }
}