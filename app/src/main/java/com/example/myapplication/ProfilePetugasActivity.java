package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfilePetugasActivity extends AppCompatActivity {

    ImageView btnMenu, btnSetting;
    Button btnPassword, btnBantuan, btnLogout;
    TextView btnLaporan;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil_petugas);

        // Inisialisasi
        btnMenu = findViewById(R.id.btnMenu);
        btnSetting = findViewById(R.id.btnSetting);

        btnLaporan = findViewById(R.id.btnLaporan);
        btnPassword = findViewById(R.id.btnPassword);
        btnBantuan = findViewById(R.id.btnBantuan);
        btnLogout = findViewById(R.id.btnLogout);

        // MENU
        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfilePetugasActivity.this,
                        "Menu ditekan",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // SETTING
        btnSetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfilePetugasActivity.this,
                        "Pengaturan dibuka",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnLaporan.setOnClickListener(v -> {
            startActivity(new Intent(
                    ProfilePetugasActivity.this,
                    LaporanInventoryActivity.class
            ));
        });

        // UBAH PASSWORD
        btnPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfilePetugasActivity.this,
                        "Membuka halaman ubah password",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // BANTUAN
        btnBantuan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfilePetugasActivity.this,
                        "Membuka bantuan & panduan",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // LOGOUT
        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(ProfilePetugasActivity.this, LoginActivity.class);

            // hapus semua activity sebelumnya (penting untuk logout)
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();
        });
    }
}