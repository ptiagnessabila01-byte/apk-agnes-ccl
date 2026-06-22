package com.example.myapplication;

import android.content.Intent;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.myapplication.api.ApiClient;

import org.json.JSONArray;
import org.json.JSONObject;

public class DashboardAdminActivity extends AppCompatActivity {

    private Button btnTambahPesanan;
    private ImageView btnLogout;

    private LinearLayout btnPesanan;
    private LinearLayout btnLaporan;
    private LinearLayout btnDataBarang;

    private TextView txtStokKritis;
    private TextView txtBarangMasuk;
    private TextView txtBarangKeluar;
    private TextView txtPesananAktif;

    RecyclerView recyclerPesanan;

    private static final String URL_DASHBOARD =
            ApiClient.BASE_URL + "dashboard_admin.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard_admin);

        initViews();

        LinearLayoutManager llm = new LinearLayoutManager(this);
        llm.setAutoMeasureEnabled(true);
        recyclerPesanan.setLayoutManager(llm);
        recyclerPesanan.setNestedScrollingEnabled(false);

        setupActions();
        loadDashboard();

        // Jadwalkan pengecekan notifikasi di background untuk Admin
        androidx.work.PeriodicWorkRequest workRequest =
                new androidx.work.PeriodicWorkRequest.Builder(
                        com.example.myapplication.worker.NotificationWorker.class,
                        15, java.util.concurrent.TimeUnit.MINUTES)
                        .build();

        androidx.work.WorkManager.getInstance(this)
                .enqueueUniquePeriodicWork(
                        "NotifAdmin",
                        androidx.work.ExistingPeriodicWorkPolicy.KEEP,
                        workRequest
                );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboard();
    }

    private void loadDashboard() {

        StringRequest request =
                new StringRequest(
                        Request.Method.GET,
                        URL_DASHBOARD,

                        response -> {

                            android.util.Log.d("ADMIN_RESPONSE", response);

                            try {

                                JSONObject obj = new JSONObject(response);

                                // Stok Kritis
                                StringBuilder stokKritisText = new StringBuilder();
                                JSONArray stokArray = obj.getJSONArray("stok_kritis_list");

                                if (stokArray.length() == 0) {
                                    stokKritisText.append("Tidak ada barang stok kritis");
                                } else {
                                    for (int i = 0; i < stokArray.length(); i++) {
                                        stokKritisText.append("• ")
                                                .append(stokArray.getString(i))
                                                .append("\n");
                                    }
                                }

                                txtStokKritis.setText(stokKritisText.toString().trim());

                                // Aktivitas Gudang
                                txtBarangMasuk.setText(obj.getString("total_barang"));
                                txtBarangKeluar.setText(obj.getString("total_pesanan"));

                                // Permintaan Pending
                                String permintaan = obj.getString("total_permintaan");
                                txtPesananAktif.setText(permintaan + " permintaan belum diproses");

                            } catch (Exception e) {

                                android.util.Log.e("ADMIN_JSON", e.toString());

                                Toast.makeText(
                                        DashboardAdminActivity.this,
                                        "Error: " + e.getMessage(),
                                        Toast.LENGTH_LONG
                                ).show();
                            }
                        },

                        error -> {

                            android.util.Log.e("ADMIN_VOLLEY", error.toString());

                            Toast.makeText(
                                    DashboardAdminActivity.this,
                                    "Gagal terhubung ke server",
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                );

        Volley.newRequestQueue(this).add(request);
    }

    private void initViews() {

        btnTambahPesanan = findViewById(R.id.btnTambahPesanan);
        btnLogout = findViewById(R.id.btnLogout);

        txtStokKritis   = findViewById(R.id.txtStokKritis);
        txtBarangMasuk  = findViewById(R.id.txtBarangMasuk);
        txtBarangKeluar = findViewById(R.id.txtBarangKeluar);
        txtPesananAktif = findViewById(R.id.txtPesananAktif);

        btnPesanan   = findViewById(R.id.btnPesanan);
        btnLaporan   = findViewById(R.id.btnLaporan);
        btnDataBarang = findViewById(R.id.btnDataBarang);

        recyclerPesanan = findViewById(R.id.recyclerPesanan);
    }

    private void setupActions() {

        btnLogout.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("USER", Context.MODE_PRIVATE);
            sp.edit().clear().apply();

            Intent intent = new Intent(DashboardAdminActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        btnTambahPesanan.setOnClickListener(v ->
                startActivity(new Intent(DashboardAdminActivity.this, TambahPesananActivity.class))
        );

        btnPesanan.setOnClickListener(v ->
                startActivity(new Intent(DashboardAdminActivity.this, DaftarPesananActivity.class))
        );

        btnLaporan.setOnClickListener(v ->
                startActivity(new Intent(DashboardAdminActivity.this, LaporanInventoryActivity.class))
        );

        btnDataBarang.setOnClickListener(v ->
                startActivity(new Intent(DashboardAdminActivity.this, DataStokBarangActivity.class))
        );
    }
}