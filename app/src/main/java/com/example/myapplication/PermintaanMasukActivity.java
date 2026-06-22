package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.RequestBarang;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PermintaanMasukActivity extends AppCompatActivity {

    ImageView btnBack;
    Button btnMenunggu;
    Button btnDisetujui;
    Button btnDitolak;
    RecyclerView recyclerPermintaan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_permintaan_masuk);

        btnBack = findViewById(R.id.btnBack);
        btnMenunggu = findViewById(R.id.btnMenunggu);
        btnDisetujui = findViewById(R.id.btnDisetujui);
        btnDitolak = findViewById(R.id.btnDitolak);

        recyclerPermintaan =
                findViewById(R.id.recyclerPermintaan);

        recyclerPermintaan.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnBack.setOnClickListener(v -> finish());

        btnMenunggu.setOnClickListener(v ->
                loadData("Menunggu")
        );

        btnDisetujui.setOnClickListener(v ->
                loadData("Disetujui")
        );

        btnDitolak.setOnClickListener(v ->
                loadData("Ditolak")
        );

        loadData("Menunggu");
    }

    private void loadData(String status) {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getRequestByStatus(status)
                .enqueue(new Callback<List<RequestBarang>>() {

                    @Override
                    public void onResponse(
                            Call<List<RequestBarang>> call,
                            Response<List<RequestBarang>> response) {

                        if(response.isSuccessful()
                                && response.body() != null){

                            List<RequestBarang> list = response.body();

                            java.util.Collections.sort(list, new java.util.Comparator<RequestBarang>() {
                                @Override
                                public int compare(RequestBarang r1, RequestBarang r2) {
                                    boolean isU1 = r1.getKode_request() != null && r1.getKode_request().startsWith("URGENT_");
                                    boolean isU2 = r2.getKode_request() != null && r2.getKode_request().startsWith("URGENT_");
                                    if (isU1 && !isU2) return -1;
                                    if (!isU1 && isU2) return 1;
                                    return 0; // maintain relative order
                                }
                            });

                            recyclerPermintaan.setAdapter(
                                    new PermintaanAdapter(
                                            PermintaanMasukActivity.this,
                                            list
                                    )
                            );

                        }else{

                            Toast.makeText(
                                    PermintaanMasukActivity.this,
                                    "Data tidak ditemukan",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<RequestBarang>> call,
                            Throwable t) {

                        Toast.makeText(
                                PermintaanMasukActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}