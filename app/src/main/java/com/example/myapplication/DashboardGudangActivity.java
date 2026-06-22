package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DashboardGudangResponse;
import com.example.myapplication.data.Pesanan;
import com.google.android.material.button.MaterialButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DashboardGudangActivity extends AppCompatActivity {

    ImageView btnNotifikasi, btnLogout;

    TextView btnLaporan;
    TextView btnPermintaanMasuk;
    TextView btnDataBarang;

    MaterialButton btnTambah;
    MaterialButton btnProsesPesanan;

    TextView tvPesananAktif;

    TextView tvRequestPending;
    TextView tvJumlahBarang;
    TextView tvStokMenipis;
    TextView tvRequestBaru;

    TextView txtStokKritis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard_gudang);

        initViews();
        setupActions();

        loadDashboard();
        loadStokKritis();

        // Jadwalkan pengecekan notifikasi di background
        androidx.work.PeriodicWorkRequest workRequest =
                new androidx.work.PeriodicWorkRequest.Builder(
                        com.example.myapplication.worker.NotificationWorker.class,
                        15, java.util.concurrent.TimeUnit.MINUTES)
                        .build();

        androidx.work.WorkManager.getInstance(this)
                .enqueueUniquePeriodicWork(
                        "NotifGudang",
                        androidx.work.ExistingPeriodicWorkPolicy.KEEP,
                        workRequest
                );
    }

    private void initViews() {

        btnNotifikasi =
                findViewById(R.id.btnNotifikasi);

        btnLogout =
                findViewById(R.id.btnLogout);

        btnPermintaanMasuk =
                findViewById(R.id.btnPermintaanMasuk);

        btnLaporan =
                findViewById(R.id.btnLaporan);

        btnDataBarang =
                findViewById(R.id.btnDataBarang);

        btnTambah =
                findViewById(R.id.btnTambah);

        btnProsesPesanan =
                findViewById(R.id.btnProsesPesanan);

        tvRequestPending =
                findViewById(R.id.tvRequestPending);

        tvJumlahBarang =
                findViewById(R.id.tvJumlahBarang);

        tvStokMenipis =
                findViewById(R.id.tvStokMenipis);

        tvRequestBaru =
                findViewById(R.id.tvRequestBaru);

        tvPesananAktif =
                findViewById(R.id.tvPesananAktif);

        txtStokKritis =
                findViewById(R.id.txtStokKritis);
    }

    private void setupActions() {

        btnNotifikasi.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                DashboardGudangActivity.this,
                                NotificationActivity.class
                        )
                )
        );

        btnLogout.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                DashboardGudangActivity.this,
                                LoginActivity.class
                        )
                )
        );

        btnProsesPesanan.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                DashboardGudangActivity.this,
                                ProsesPesananActivity.class
                        )
                )
        );

        btnPermintaanMasuk.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                DashboardGudangActivity.this,
                                PermintaanMasukActivity.class
                        )
                )
        );

        btnLaporan.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                DashboardGudangActivity.this,
                                LaporanInventoryActivity.class
                        )
                )
        );

        btnTambah.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                DashboardGudangActivity.this,
                                TambahBarangActivity.class
                        )
                )
        );

        btnDataBarang.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                DashboardGudangActivity.this,
                                DataStokBarangActivity.class
                        )
                )
        );
    }

    private void loadDashboard() {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getDashboardGudang()
                .enqueue(new Callback<DashboardGudangResponse>() {

                    @Override
                    public void onResponse(
                            Call<DashboardGudangResponse> call,
                            Response<DashboardGudangResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null) {

                            DashboardGudangResponse data =
                                    response.body();

                            tvRequestPending.setText(
                                    data.getRequest_pending()
                            );

                            tvJumlahBarang.setText(
                                    data.getJumlah_barang()
                            );

                            tvStokMenipis.setText(
                                    data.getStok_menipis()
                            );

                            tvRequestBaru.setText(
                                    data.getRequest_baru()
                            );

                            tvPesananAktif.setText(
                                    data.getPesanan_aktif()
                            );

                            Log.d("DASHBOARD",
                                    "Loaded");
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<DashboardGudangResponse> call,
                            Throwable t) {

                        Toast.makeText(
                                DashboardGudangActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }

    private void loadStokKritis() {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getStokKritis()
                .enqueue(new Callback<List<Barang>>() {

                    @Override
                    public void onResponse(
                            Call<List<Barang>> call,
                            Response<List<Barang>> response) {

                        if(response.isSuccessful()
                                && response.body() != null){

                            List<Barang> listBarang = response.body();
                            StringBuilder stokKritisText = new StringBuilder();

                            if (listBarang.isEmpty()) {
                                stokKritisText.append("Tidak ada barang stok kritis");
                            } else {
                                for (Barang b : listBarang) {
                                    stokKritisText.append("• ")
                                            .append(b.getNama_barang())
                                            .append(" (Sisa: ")
                                            .append(b.getStock_balance_qty())
                                            .append(" ")
                                            .append(b.getSatuan())
                                            .append(")\n");
                                }
                            }

                            txtStokKritis.setText(stokKritisText.toString().trim());
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<Barang>> call,
                            Throwable t) {

                    }
                });
    }



}