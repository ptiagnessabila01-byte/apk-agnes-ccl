package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TambahBarangActivity extends AppCompatActivity {

    Spinner spSatuan;

    MaterialButton btnSimpan;

    ImageView btnBack;

    EditText etKategori;
    EditText etMerk;
    EditText etSpesifikasi;
    EditText etJumlahMasuk;
    EditText etTanggalMasuk;

    EditText etPenerima;
    EditText etCatatan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_barang);

        initViews();
        setupSpinner();
        setupActions();
    }

    private void initViews() {

        spSatuan = findViewById(R.id.spSatuan);

        btnSimpan = findViewById(R.id.btnSimpan);

        btnBack = findViewById(R.id.btnBack);

        etKategori =
                findViewById(R.id.etKategori);

        etMerk =
                findViewById(R.id.etMerk);

        etSpesifikasi =
                findViewById(R.id.etSpesifikasi);

        etJumlahMasuk =
                findViewById(R.id.etJumlahMasuk);

        etTanggalMasuk =
                findViewById(R.id.etTanggalMasuk);

        etPenerima =
                findViewById(R.id.etPenerima);

        etCatatan =
                findViewById(R.id.etCatatan);
    }

    private void setupSpinner() {

        String[] satuan = {
                "Pilih Satuan",
                "LTR",
                "KG",
                "PCS",
                "UNIT"
        };

        ArrayAdapter<String> satuanAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        satuan
                );

        spSatuan.setAdapter(satuanAdapter);
    }

    private void setupActions() {

        btnBack.setOnClickListener(v -> finish());

        etTanggalMasuk.setOnClickListener(v ->
                showDatePicker()
        );

        btnSimpan.setOnClickListener(v ->
                simpanBarang()
        );
    }

    private void simpanBarang() {

        String kategori =
                etKategori.getText().toString().trim();

        String merk =
                etMerk.getText().toString().trim();

        String spesifikasi =
                etSpesifikasi.getText().toString().trim();

        String namaBarang =
                kategori + ";" +
                        merk + ";" +
                        spesifikasi;

        String satuan =
                spSatuan.getSelectedItem().toString();

        String tanggal =
                etTanggalMasuk.getText()
                        .toString()
                        .trim();

        String openingBalance =
                etJumlahMasuk.getText()
                        .toString()
                        .trim();

        String penerima =
                etPenerima.getText()
                        .toString()
                        .trim();

        String catatan =
                etCatatan.getText()
                        .toString()
                        .trim();

        if (kategori.isEmpty()) {
            etKategori.setError("Kategori wajib diisi");
            return;
        }

        if (merk.isEmpty()) {
            etMerk.setError("Merk wajib diisi");
            return;
        }

        if (spesifikasi.isEmpty()) {
            etSpesifikasi.setError("Spesifikasi wajib diisi");
            return;
        }

        if (satuan.equals("Pilih Satuan")) {

            Toast.makeText(
                    this,
                    "Pilih satuan",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (tanggal.isEmpty()) {

            etTanggalMasuk.setError(
                    "Tanggal wajib diisi"
            );

            return;
        }

        if (openingBalance.isEmpty()) {

            etJumlahMasuk.setError(
                    "Opening balance wajib diisi"
            );

            return;
        }

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.tambahBarang(
                namaBarang,
                satuan,
                tanggal,
                openingBalance,
                penerima,
                catatan
        ).enqueue(new Callback<DefaultResponse>() {

            @Override
            public void onResponse(
                    Call<DefaultResponse> call,
                    Response<DefaultResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().isSuccess()) {

                    Toast.makeText(
                            TambahBarangActivity.this,
                            response.body().getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();

                    startActivity(
                            new Intent(
                                    TambahBarangActivity.this,
                                    DataStokBarangActivity.class
                            )
                    );

                    finish();

                } else {

                    Toast.makeText(
                            TambahBarangActivity.this,
                            "Gagal menyimpan data",
                            Toast.LENGTH_LONG
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    Call<DefaultResponse> call,
                    Throwable t) {

                Log.e(
                        "TAMBAH_BARANG",
                        t.getMessage()
                );

                Toast.makeText(
                        TambahBarangActivity.this,
                        "Error : " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    private void showDatePicker() {

        Calendar calendar =
                Calendar.getInstance();

        DatePickerDialog dialog =
                new DatePickerDialog(
                        this,
                        (view, year, month, day) -> {

                            Calendar selected =
                                    Calendar.getInstance();

                            selected.set(
                                    year,
                                    month,
                                    day
                            );

                            String tanggal =
                                    new SimpleDateFormat(
                                            "yyyy-MM-dd",
                                            Locale.getDefault()
                                    ).format(
                                            selected.getTime()
                                    );

                            etTanggalMasuk.setText(
                                    tanggal
                            );
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                );

        dialog.show();
    }
}