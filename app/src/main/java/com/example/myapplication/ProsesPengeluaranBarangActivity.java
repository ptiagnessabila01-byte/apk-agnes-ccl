package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProsesPengeluaranBarangActivity
        extends AppCompatActivity {

    Button btnPlus;
    Button btnMinus;
    Button btnSimpan;

    EditText etJumlah;
    EditText tvTanggalKeluar;

    TextView tvStokAkhir;
    TextView tvStokAwal;
    TextView tvNamaBarang;
    TextView tvJumlahRequest;
    TextView tvUsername;

    String idRequest;
    String idBarang;

    String namaBarang;
    String jumlahRequest;
    String username;

    int stokAwal = 0;
    int jumlahKeluar = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(
                R.layout.activity_proses_pengeluaran_barang
        );

        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnSimpan = findViewById(R.id.btnSimpan);

        etJumlah = findViewById(R.id.etJumlah);

        tvTanggalKeluar =
                findViewById(R.id.tvTanggalKeluar);

        tvStokAkhir =
                findViewById(R.id.tvStokAkhir);
                
        tvStokAwal =
                findViewById(R.id.tvStokAwal);

        tvNamaBarang =
                findViewById(R.id.tvNamaBarang);

        tvJumlahRequest =
                findViewById(R.id.tvJumlahRequest);

        tvUsername =
                findViewById(R.id.tvUsername);

        idRequest =
                getIntent().getStringExtra(
                        "id_request"
                );

        idBarang =
                getIntent().getStringExtra(
                        "id_barang"
                );

        Toast.makeText(
                this,
                "idBarang = " + idBarang,
                Toast.LENGTH_LONG
        ).show();

        namaBarang =
                getIntent().getStringExtra(
                        "nama_barang"
                );

        jumlahRequest =
                getIntent().getStringExtra(
                        "jumlah"
                );

        username =
                getIntent().getStringExtra(
                        "username"
                );
                
        String stokStr = 
                getIntent().getStringExtra(
                        "stok"
                );
                
        if (stokStr != null && !stokStr.isEmpty()) {
            try {
                stokAwal = (int) Double.parseDouble(stokStr);
            } catch (Exception e) {}
        }
        
        if (jumlahRequest != null && !jumlahRequest.isEmpty()) {
            try {
                jumlahKeluar = (int) Double.parseDouble(jumlahRequest);
            } catch (Exception e) {}
        }
        
        tvStokAwal.setText(stokAwal + " pcs");

        tvNamaBarang.setText(
                namaBarang
        );

        tvJumlahRequest.setText(
                jumlahRequest + " pcs"
        );

        tvUsername.setText(
                username
        );

        String tanggal =
                new SimpleDateFormat(
                        "dd-MM-yyyy",
                        Locale.getDefault()
                ).format(new Date());

        tvTanggalKeluar.setText(
                tanggal
        );

        etJumlah.setText(
                String.valueOf(jumlahKeluar)
        );

        updateStok();

        btnPlus.setOnClickListener(v -> {

            if (jumlahKeluar < stokAwal) {

                jumlahKeluar++;

                etJumlah.setText(
                        String.valueOf(
                                jumlahKeluar
                        )
                );

                updateStok();
            }
        });

        btnMinus.setOnClickListener(v -> {

            if (jumlahKeluar > 1) {

                jumlahKeluar--;

                etJumlah.setText(
                        String.valueOf(
                                jumlahKeluar
                        )
                );

                updateStok();
            }
        });

        btnSimpan.setOnClickListener(v -> {

            ApiService api =
                    ApiClient.getClient()
                            .create(ApiService.class);

            api.simpanPengeluaran(
                    idRequest,
                    idBarang,
                    etJumlah.getText().toString(),
                    "-"
            ).enqueue(
                    new Callback<DefaultResponse>() {

                        @Override
                        public void onResponse(
                                Call<DefaultResponse> call,
                                Response<DefaultResponse> response) {

                            if (response.isSuccessful()
                                    && response.body() != null
                                    && response.body().isSuccess()) {

                                Intent intent =
                                        new Intent(
                                                ProsesPengeluaranBarangActivity.this,
                                                BerhasilPengeluaranActivity.class
                                        );

                                intent.putExtra(
                                        "nama_barang",
                                        namaBarang
                                );

                                intent.putExtra(
                                        "jumlah",
                                        etJumlah.getText().toString()
                                );

                                intent.putExtra(
                                        "username",
                                        username
                                );

                                startActivity(intent);

                                finish();
                            } else {

                                Toast.makeText(
                                        ProsesPengeluaranBarangActivity.this,
                                        "Gagal menyimpan",
                                        Toast.LENGTH_LONG
                                ).show();
                            }
                        }

                        @Override
                        public void onFailure(
                                Call<DefaultResponse> call,
                                Throwable t) {

                            Toast.makeText(
                                    ProsesPengeluaranBarangActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
        });
    }

    private void updateStok() {

        int stokAkhir =
                stokAwal - jumlahKeluar;

        tvStokAkhir.setText(
                stokAkhir + " pcs"
        );
    }
}