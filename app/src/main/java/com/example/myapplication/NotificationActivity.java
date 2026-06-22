package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.Notifikasi;
import com.google.android.material.button.MaterialButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NotificationActivity extends AppCompatActivity {

    ImageView btnBack;

    MaterialButton btnSemua;
    MaterialButton btnMenunggu;
    MaterialButton btnDisetujui;
    MaterialButton btnDitolak;

    RecyclerView recyclerNotifikasi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        btnBack = findViewById(R.id.btnBack);

        btnSemua = findViewById(R.id.btnSemua);
        btnMenunggu = findViewById(R.id.btnMenunggu);
        btnDisetujui = findViewById(R.id.btnDisetujui);
        btnDitolak = findViewById(R.id.btnDitolak);

        recyclerNotifikasi =
                findViewById(R.id.recyclerNotifikasi);

        recyclerNotifikasi.setLayoutManager(
                new LinearLayoutManager(this)
        );

        setupActions();

        loadNotifikasi("Menunggu");

        btnSemua.setOnClickListener(v -> {
            loadNotifikasi("");
        });

        btnMenunggu.setOnClickListener(v -> {
            loadNotifikasi("Menunggu");
        });

        btnDisetujui.setOnClickListener(v -> {
            loadNotifikasi("Disetujui");
        });

        btnDitolak.setOnClickListener(v -> {
            loadNotifikasi("Ditolak");
        });
    }

    private void loadNotifikasi(String status) {

        SharedPreferences sp =
                getSharedPreferences("USER", MODE_PRIVATE);

        String idUser =
                sp.getString("id_user", "");
                
        String role =
                sp.getString("role", "");

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getNotifikasiByStatus(
                idUser,
                role,
                status
        ).enqueue(new Callback<List<Notifikasi>>() {

            @Override
            public void onResponse(
                    Call<List<Notifikasi>> call,
                    Response<List<Notifikasi>> response) {

                if(response.isSuccessful()
                        && response.body()!=null){

                    Toast.makeText(
                            NotificationActivity.this,
                            "Jumlah data : "
                                    + response.body().size(),
                            Toast.LENGTH_LONG
                    ).show();

                    NotifikasiAdapter adapter =
                            new NotifikasiAdapter(
                                    response.body()
                            );

                    recyclerNotifikasi.setAdapter(
                            adapter
                    );

                } else {

                    Toast.makeText(
                            NotificationActivity.this,
                            "Response kosong",
                            Toast.LENGTH_LONG
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    Call<List<Notifikasi>> call,
                    Throwable t) {

                t.printStackTrace();

                Toast.makeText(
                        NotificationActivity.this,
                        "ERROR = " + t.toString(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    private void setupActions() {

        SharedPreferences sp =
                getSharedPreferences("USER", MODE_PRIVATE);

        String role =
                sp.getString("role", "");

        btnBack.setOnClickListener(v -> {

            Intent intent;

            if(role.equalsIgnoreCase("admin")){

                intent = new Intent(
                        this,
                        DashboardAdminActivity.class
                );

            }else if(role.equalsIgnoreCase("karyawan")){

                intent = new Intent(
                        this,
                        DashboardKaryawanActivity.class
                );

            }else{

                intent = new Intent(
                        this,
                        DashboardGudangActivity.class
                );
            }

            startActivity(intent);
            finish();
        });
    }
}