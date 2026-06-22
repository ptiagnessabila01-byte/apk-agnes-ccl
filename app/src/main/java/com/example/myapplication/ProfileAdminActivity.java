package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class ProfileAdminActivity extends AppCompatActivity {

    MaterialButton btnManajemenUser,
            btnBackup,
            btnPengaturan,
            btnLogAktivitas,
            btnUbahPassword,
            btnLogout;

    ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_admin);

        btnBack = findViewById(R.id.btnBack);

        btnManajemenUser = findViewById(R.id.btnManajemenUser);
        btnBackup = findViewById(R.id.btnBackup);
        btnPengaturan = findViewById(R.id.btnPengaturan);
        btnLogAktivitas = findViewById(R.id.btnLogAktivitas);
        btnUbahPassword = findViewById(R.id.btnUbahPassword);
        btnLogout = findViewById(R.id.btnLogout);

        btnBack.setOnClickListener(v -> finish());

        btnManajemenUser.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Manajemen Pengguna",
                        Toast.LENGTH_SHORT).show());

        btnBackup.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Backup Data",
                        Toast.LENGTH_SHORT).show());

        btnPengaturan.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Pengaturan",
                        Toast.LENGTH_SHORT).show());

        btnLogAktivitas.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Log Aktivitas",
                        Toast.LENGTH_SHORT).show());

        btnUbahPassword.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Ubah Password",
                        Toast.LENGTH_SHORT).show());

        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileAdminActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}