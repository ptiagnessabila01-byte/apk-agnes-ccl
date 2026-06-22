package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DataStokBarangActivity extends AppCompatActivity {

    private RecyclerView recyclerBarang;
    private EditText etSearch;

    private ArrayList<Barang> listBarang;
    private ArrayList<Barang> listMaster;

    private BarangAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_stok_barang);

        etSearch = findViewById(R.id.etSearch);
        recyclerBarang = findViewById(R.id.recyclerBarang);

        recyclerBarang.setLayoutManager(
                new LinearLayoutManager(this)
        );

        listBarang = new ArrayList<>();
        listMaster = new ArrayList<>();

        adapter = new BarangAdapter(
                this,
                listBarang
        );

        recyclerBarang.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s,
                    int start,
                    int count,
                    int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s,
                    int start,
                    int before,
                    int count) {

                filterData(s.toString());
            }

            @Override
            public void afterTextChanged(
                    Editable s) {
            }
        });

        loadBarang();
    }

    private void loadBarang() {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getBarang().enqueue(
                new Callback<List<Barang>>() {

                    @Override
                    public void onResponse(
                            Call<List<Barang>> call,
                            Response<List<Barang>> response) {

                        if (response.isSuccessful()
                                && response.body() != null) {

                            listBarang.clear();
                            listMaster.clear();

                            listBarang.addAll(response.body());
                            listMaster.addAll(response.body());

                            adapter.notifyDataSetChanged();

                        } else {

                            Toast.makeText(
                                    DataStokBarangActivity.this,
                                    "Data barang tidak ditemukan",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<Barang>> call,
                            Throwable t) {

                        Toast.makeText(
                                DataStokBarangActivity.this,
                                "Error : " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }

    private void filterData(String keyword) {

        ArrayList<Barang> hasil =
                new ArrayList<>();

        String cari =
                keyword.toLowerCase().trim();

        for (Barang barang : listMaster) {

            boolean cocokNama =
                    barang.getNama_barang() != null &&
                            barang.getNama_barang()
                                    .toLowerCase()
                                    .contains(cari);

            boolean cocokSatuan =
                    barang.getSatuan() != null &&
                            barang.getSatuan()
                                    .toLowerCase()
                                    .contains(cari);

            boolean cocokStok =
                    barang.getStock_balance_qty() != null &&
                            barang.getStock_balance_qty()
                                    .toLowerCase()
                                    .contains(cari);

            if (cocokNama ||
                    cocokSatuan ||
                    cocokStok) {

                hasil.add(barang);
            }
        }

        adapter = new BarangAdapter(
                this,
                hasil
        );

        recyclerBarang.setAdapter(adapter);
    }

}
