package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BerhasilPengeluaranActivity
        extends AppCompatActivity {

    Button btnDashboard;
    Button btnLain;

    View backdrop;

    TextView tvInfoBarang;
    TextView tvInfoUser;
    TextView tvBarangKeluar;
    TextView tvJumlahKeluar;
    TextView tvPenerima;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_berhasil_pengeluaran
        );

        btnDashboard =
                findViewById(R.id.btnDashboard);

        btnLain =
                findViewById(R.id.btnLain);

        backdrop =
                findViewById(R.id.backdrop);

        tvInfoBarang =
                findViewById(R.id.tvInfoBarang);

        tvInfoUser =
                findViewById(R.id.tvInfoUser);

        tvBarangKeluar =
                findViewById(R.id.tvBarangKeluar);

        tvJumlahKeluar =
                findViewById(R.id.tvJumlahKeluar);

        tvPenerima =
                findViewById(R.id.tvPenerima);

        String namaBarang =
                getIntent().getStringExtra("nama_barang");

        String jumlah =
                getIntent().getStringExtra("jumlah");

        String username =
                getIntent().getStringExtra("username");

        tvInfoBarang.setText(
                "Pengeluaran "
                        + jumlah
                        + " pcs "
                        + namaBarang
                        + " berhasil dicatat"
        );

        tvInfoUser.setText(
                "Karyawan "
                        + username
                        + " telah diberitahu"
        );

        tvBarangKeluar.setText(
                namaBarang
        );

        tvJumlahKeluar.setText(
                jumlah
        );

        tvPenerima.setText(
                username
        );

        btnDashboard.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            BerhasilPengeluaranActivity.this,
                            DashboardGudangActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
                            | Intent.FLAG_ACTIVITY_NEW_TASK
            );

            startActivity(intent);

            finish();
        });

        btnLain.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            BerhasilPengeluaranActivity.this,
                            PermintaanMasukActivity.class
                    );

            startActivity(intent);

            finish();
        });

        backdrop.setOnClickListener(v -> {
            finish();
        });
    }
}