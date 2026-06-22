package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import com.example.myapplication.data.PesananItem;
import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TambahPesananActivity extends AppCompatActivity {

    ImageView btnBack;

    private String lastIdBarang = "";
    private String lastJumlah = "";
    private String lastNamaBarang = "";
    EditText edtAlamatVendor;
    EditText edtEmailVendor;
    EditText edtWaVendor;
    EditText edtJumlah;
    EditText edtPemesan;
    EditText edtAlamatPemesan;
    EditText edtTanggalPesan;
    EditText edtTanggalKirim;

    Spinner spBarang;
    ArrayList<Barang> listBarang = new ArrayList<>();

    AutoCompleteTextView edtVendor;

    MaterialButton btnLanjut;

    RecyclerView recyclerKeranjang;
    Button btnTambahKeranjang;

    Calendar calendar;

    ArrayList<PesananItem> keranjang =
            new ArrayList<>();

    KeranjangPesananAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_pesanan);

        recyclerKeranjang =
                findViewById(R.id.recyclerKeranjang);

        btnTambahKeranjang =
                findViewById(R.id.btnTambahKeranjang);

        recyclerKeranjang.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter =
                new KeranjangPesananAdapter(
                        keranjang
                );

        recyclerKeranjang.setAdapter(
                adapter
        );

        btnBack = findViewById(R.id.btnBack);

        edtTanggalPesan = findViewById(R.id.edtTanggalPesan);
        edtTanggalKirim = findViewById(R.id.edtTanggalKirim);

        edtVendor = findViewById(R.id.edtVendor);

        edtAlamatVendor =
                findViewById(R.id.edtAlamatVendor);

        edtEmailVendor =
                findViewById(R.id.edtEmailVendor);

        edtWaVendor =
                findViewById(R.id.edtWaVendor);

        spBarang =
                findViewById(R.id.spBarang);

        edtJumlah =
                findViewById(R.id.edtJumlah);

        edtPemesan =
                findViewById(R.id.edtPemesan);

        edtAlamatPemesan =
                findViewById(R.id.edtAlamatPemesan);

        btnLanjut =
                findViewById(R.id.btnLanjut);

        calendar = Calendar.getInstance();

        btnBack.setOnClickListener(v -> finish());

        edtTanggalPesan.setOnClickListener(
                v -> showDatePicker(edtTanggalPesan)
        );

        edtTanggalKirim.setOnClickListener(
                v -> showDatePicker(edtTanggalKirim)
        );

        loadSpinnerBarang();

        btnTambahKeranjang.setOnClickListener(v -> {

            if (spBarang.getSelectedItem() == null) {
                Toast.makeText(this, "Tunggu hingga data barang dimuat", Toast.LENGTH_SHORT).show();
                return;
            }

            Barang selectedBarang = (Barang) spBarang.getSelectedItem();
            String idBarang = selectedBarang.getId_barang();
            String namaBarang = selectedBarang.getNama_barang();

            String jumlah =
                    edtJumlah.getText().toString().trim();

            if(idBarang.isEmpty()
                    || namaBarang.isEmpty()
                    || jumlah.isEmpty()){

                Toast.makeText(
                        this,
                        "Lengkapi data barang dan jumlah",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            lastIdBarang = idBarang;
            lastJumlah = jumlah;
            lastNamaBarang = namaBarang;

            keranjang.add(
                    new PesananItem(
                            idBarang,
                            namaBarang,
                            jumlah
                    )
            );

            adapter.notifyDataSetChanged();

            edtJumlah.setText("");

            Toast.makeText(
                    this,
                    "Barang berhasil ditambahkan",
                    Toast.LENGTH_SHORT
            ).show();

            Log.d(
                    "KERANJANG",
                    "lastIdBarang=" + lastIdBarang +
                            "\nlastJumlah=" + lastJumlah +
                            "\nlastNamaBarang=" + lastNamaBarang
            );
        });

        btnLanjut.setOnClickListener(v -> {

            if(keranjang.size() == 0){
                Toast.makeText(this, "Tambahkan minimal 1 barang", Toast.LENGTH_SHORT).show();
                return;
            }

            String vendorText = edtVendor.getText().toString().trim();
            if(vendorText.isEmpty()){
                edtVendor.setError("Nama vendor wajib diisi");
                edtVendor.requestFocus();
                return;
            }

            // Buat ringkasan nama barang dan jumlah dari seluruh keranjang
            StringBuilder namaBarangSb = new StringBuilder();
            StringBuilder jumlahSb = new StringBuilder();
            for(int i = 0; i < keranjang.size(); i++){
                namaBarangSb.append(keranjang.get(i).getNamaBarang());
                jumlahSb.append(keranjang.get(i).getJumlah());
                if(i < keranjang.size() - 1){
                    namaBarangSb.append(", ");
                    jumlahSb.append(", ");
                }
            }

            Intent intent = new Intent(TambahPesananActivity.this, RingkasanPesananActivity.class);

            intent.putExtra("vendor", vendorText);
            intent.putExtra("alamat_vendor", edtAlamatVendor.getText().toString());
            intent.putExtra("email_vendor", edtEmailVendor.getText().toString());
            intent.putExtra("wa_vendor", edtWaVendor.getText().toString());
            intent.putExtra("nama_barang", namaBarangSb.toString());
            intent.putExtra("jumlah", jumlahSb.toString());
            intent.putExtra("id_barang", lastIdBarang);
            intent.putExtra("pemesan", edtPemesan.getText().toString());
            intent.putExtra("alamat_pemesan", edtAlamatPemesan.getText().toString());
            intent.putExtra("tanggal_pesan", edtTanggalPesan.getText().toString());
            intent.putExtra("estimasi_kirim", edtTanggalKirim.getText().toString());

            startActivity(intent);

        });

    }

    private void loadSpinnerBarang() {
        ApiService api = ApiClient.getClient().create(ApiService.class);
        api.getBarang().enqueue(new Callback<List<Barang>>() {
            @Override
            public void onResponse(Call<List<Barang>> call, Response<List<Barang>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listBarang.clear();
                    listBarang.addAll(response.body());
                    
                    ArrayAdapter<Barang> spinnerAdapter = new ArrayAdapter<>(TambahPesananActivity.this, android.R.layout.simple_spinner_item, listBarang);
                    spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spBarang.setAdapter(spinnerAdapter);
                } else {
                    Toast.makeText(TambahPesananActivity.this, "Gagal memuat data barang", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Barang>> call, Throwable t) {
                Toast.makeText(TambahPesananActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showDatePicker(EditText editText) {

        DatePickerDialog datePickerDialog =
                new DatePickerDialog(
                        this,
                        (view, year, month, dayOfMonth) -> {

                            Calendar selectedDate =
                                    Calendar.getInstance();

                            selectedDate.set(
                                    year,
                                    month,
                                    dayOfMonth
                            );

                            SimpleDateFormat sdf =
                                    new SimpleDateFormat(
                                            "yyyy-MM-dd",
                                            Locale.getDefault()
                                    );

                            editText.setText(
                                    sdf.format(
                                            selectedDate.getTime()
                                    )
                            );
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                );

        datePickerDialog.show();
    }
}