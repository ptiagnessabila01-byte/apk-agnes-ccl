package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.Pesanan;
import com.google.android.material.button.MaterialButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProsesPesananActivity extends AppCompatActivity {

    RecyclerView     recyclerPesanan;
    ImageView        btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proses_pesanan);

        recyclerPesanan = findViewById(R.id.recyclerPesanan);
        btnBack         = findViewById(R.id.btnBack);

        recyclerPesanan.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnBack.setOnClickListener(v -> finish());

        loadData();
    }

    // onActivityResult untuk scan dihapus

    private void loadData() {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getPesanan().enqueue(
                new Callback<List<Pesanan>>() {

                    @Override
                    public void onResponse(
                            Call<List<Pesanan>> call,
                            Response<List<Pesanan>> response) {

                        Log.d(
                                "PESANAN_API",
                                "success = " + response.isSuccessful()
                        );

                        if (response.body() != null) {

                            Log.d(
                                    "PESANAN_API",
                                    "jumlah data = " + response.body().size()
                            );
                        }

                        if (response.isSuccessful()
                                && response.body() != null) {

                            recyclerPesanan.setAdapter(
                                    new ProsesPesananAdapter(
                                            ProsesPesananActivity.this,
                                            response.body()
                                    )
                            );

                        } else {

                            Toast.makeText(
                                    ProsesPesananActivity.this,
                                    "Data pesanan kosong",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<Pesanan>> call,
                            Throwable t) {

                        Log.e(
                                "PESANAN_API",
                                t.getMessage() == null
                                        ? "Unknown Error"
                                        : t.getMessage()
                        );

                        Toast.makeText(
                                ProsesPesananActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }
}