package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.data.DashboardKaryawanResponse;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Response;
import android.content.SharedPreferences;
import android.widget.Toast;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;

import retrofit2.Callback;
import retrofit2.Response;

public class DashboardKaryawanActivity extends AppCompatActivity {

    RelativeLayout btnNotifikasi;
    MaterialButton btnAjukan;
    TextView tvTanggal;
    TextView tvMenunggu;
    TextView tvDisetujui;
    TextView tvDitolak;
    LinearLayout btnLogout;
    LinearLayout btnLaporan, btnDataBarang;;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard_karyawan);

        initViews();

        // SET TANGGAL
        setTanggalSekarang();

        setupActions();
        loadDashboard();

        // Jadwalkan pengecekan notifikasi di background
        androidx.work.PeriodicWorkRequest workRequest =
                new androidx.work.PeriodicWorkRequest.Builder(
                        com.example.myapplication.worker.NotificationWorker.class,
                        15, java.util.concurrent.TimeUnit.MINUTES)
                        .build();

        androidx.work.WorkManager.getInstance(this)
                .enqueueUniquePeriodicWork(
                        "NotifKaryawan",
                        androidx.work.ExistingPeriodicWorkPolicy.KEEP,
                        workRequest
                );
    }

    private void initViews() {

        btnNotifikasi = findViewById(R.id.btnNotifikasi);
        btnAjukan = findViewById(R.id.btnAjukan);

        btnDataBarang = findViewById(R.id.btnDataBarang);
        btnLaporan = findViewById(R.id.btnLaporan);

        tvTanggal = findViewById(R.id.tvTanggal);
        tvMenunggu = findViewById(R.id.tvMenunggu);
        tvDisetujui = findViewById(R.id.tvDisetujui);
        tvDitolak = findViewById(R.id.tvDitolak);
        btnLogout = findViewById(R.id.btnLogout);

        btnLogout.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardKaryawanActivity.this,
                            LoginActivity.class
                    );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);

            finish();
        });
    }

    private void setTanggalSekarang() {

        SimpleDateFormat sdf = new SimpleDateFormat(
                "EEEE, dd MMMM yyyy • HH:mm",
                new Locale("id", "ID")
        );

        String tanggal = sdf.format(new Date());

        tvTanggal.setText(tanggal);
    }

    private void setupActions() {

        btnAjukan.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardKaryawanActivity.this,
                    PengajuanBarangActivity.class
            ));
        });

        btnNotifikasi.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardKaryawanActivity.this,
                    NotificationActivity.class
            ));
        });

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardKaryawanActivity.this,
                    LoginActivity.class
            ));
        });

        btnDataBarang.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardKaryawanActivity.this,
                    DataStokBarangActivity.class
            ));
        });

        btnLaporan.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardKaryawanActivity.this,
                    LaporanInventoryActivity.class
            ));
        });

    }

    private void loadDashboard() {

        SharedPreferences sp =
                getSharedPreferences("USER", MODE_PRIVATE);

        String idUser =
                sp.getString("id_user", "");

        Toast.makeText(
                this,
                "ID USER = " + idUser,
                Toast.LENGTH_LONG
        ).show();

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getDashboardKaryawan(idUser)
                .enqueue(new Callback<DashboardKaryawanResponse>() {

                    @Override
                    public void onResponse(
                            Call<DashboardKaryawanResponse> call,
                            Response<DashboardKaryawanResponse> response) {

                        if(response.isSuccessful()
                                && response.body() != null){

                            tvMenunggu.setText(
                                    response.body().getMenunggu()
                            );

                            tvDisetujui.setText(
                                    response.body().getDisetujui()
                            );

                            tvDitolak.setText(
                                    response.body().getDitolak()
                            );
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<DashboardKaryawanResponse> call,
                            Throwable t) {

                    }
                });
    }
}