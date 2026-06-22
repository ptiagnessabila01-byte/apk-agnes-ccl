package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class ProfileKaryawanActivity extends AppCompatActivity {

    ImageView btnBack, btnMore;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_karyawan);

        btnBack = findViewById(R.id.btnBack);
        btnMore = findViewById(R.id.btnMore);
        btnLogout = findViewById(R.id.btnLogout);

        btnBack.setOnClickListener(v -> finish());

        btnMore.setOnClickListener(v ->
                Toast.makeText(this, "Menu lainnya", Toast.LENGTH_SHORT).show()
        );

        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(ProfileKaryawanActivity.this, LoginActivity.class);

            // hapus semua activity sebelumnya (penting untuk logout)
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();
        });
    }
}