package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class DetailDataBarangActivity extends AppCompatActivity {

    ImageView btnBack, btnEdit;

    Button btnPindah;

    LinearLayout navDashboard, navStok, navRequest, navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_data_barang);

        // TOPBAR
        btnBack = findViewById(R.id.btnBack);
        btnEdit = findViewById(R.id.btnEdit);

        // BUTTON
        btnPindah = findViewById(R.id.btnPindah);

        // NAVIGATION
        navDashboard = findViewById(R.id.navDashboard);
        navStok = findViewById(R.id.navStok);
        navRequest = findViewById(R.id.navRequest);
        navProfile = findViewById(R.id.navProfile);

        // BACK
        btnBack.setOnClickListener(v -> finish());

        // EDIT
        btnEdit.setOnClickListener(v ->
                Toast.makeText(this,
                        "Edit Barang",
                        Toast.LENGTH_SHORT).show());


        // PINDAH LOKASI
        btnPindah.setOnClickListener(v ->
                Toast.makeText(this,
                        "Pindah lokasi barang",
                        Toast.LENGTH_SHORT).show());

        // BOTTOM NAVIGATION
        navDashboard.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Dashboard",
                        Toast.LENGTH_SHORT).show());

        navStok.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Stok",
                        Toast.LENGTH_SHORT).show());

        navRequest.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Request",
                        Toast.LENGTH_SHORT).show());

        navProfile.setOnClickListener(v ->
                Toast.makeText(this,
                        "Menu Profil",
                        Toast.LENGTH_SHORT).show());
    }
}

