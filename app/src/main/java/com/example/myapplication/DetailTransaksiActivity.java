package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailTransaksiActivity extends AppCompatActivity {

    ImageView btnBack, btnShare;
    Button btnKembali;

    TextView tvNamaBarang;
    TextView tvJumlah;
    TextView tvTanggal;
    TextView tvUsername;
    TextView tvCatatan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_transaksi);

        btnBack = findViewById(R.id.btnBack);
        btnShare = findViewById(R.id.btnShare);
        btnKembali = findViewById(R.id.btnKembali);

        tvNamaBarang = findViewById(R.id.tvNamaBarang);
        tvJumlah = findViewById(R.id.tvJumlah);
        tvTanggal = findViewById(R.id.tvTanggal);
        tvUsername = findViewById(R.id.tvUsername);
        tvCatatan = findViewById(R.id.tvCatatan);

        String namaBarang =
                getIntent().getStringExtra(
                        "nama_barang"
                );

        String jumlah =
                getIntent().getStringExtra(
                        "jumlah"
                );

        String username =
                getIntent().getStringExtra(
                        "username"
                );

        String tanggal =
                getIntent().getStringExtra(
                        "tanggal"
                );

        String catatan =
                getIntent().getStringExtra(
                        "catatan"
                );

        if (namaBarang != null)
            tvNamaBarang.setText(namaBarang);

        if (jumlah != null)
            tvJumlah.setText(jumlah + " pcs");

        if (tanggal != null)
            tvTanggal.setText(tanggal);

        if (username != null)
            tvUsername.setText(username);

        if (catatan != null)
            tvCatatan.setText(catatan);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String pesan =
                        "DETAIL TRANSAKSI\n\n" +
                                "Nama Barang : " + namaBarang + "\n" +
                                "Jumlah : " + jumlah + " pcs\n" +
                                "Penerima : " + username + "\n" +
                                "Tanggal : " + tanggal + "\n" +
                                "Catatan : " + catatan;

                Toast.makeText(
                        DetailTransaksiActivity.this,
                        pesan,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}