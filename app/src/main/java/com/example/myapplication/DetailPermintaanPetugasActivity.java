package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;
import com.example.myapplication.data.RequestBarang;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailPermintaanPetugasActivity
        extends AppCompatActivity {

    ImageView btnBack;

    Button btnTolak;
    Button btnSetujui;

    TextView txtKodeRequest;
    TextView txtStatus;
    TextView txtTotalBarang;
    
    TextView txtUsername;
    TextView txtTanggal;
    TextView txtIdBarang;
    TextView txtSku;
    TextView txtJumlah;
    TextView txtNamaBarang;
    TextView txtAksiPetugas;
    TextView txtKeterangan;
    TextView txtStok;

    RecyclerView recyclerBarang;
    private List<RequestBarang> detailRequestList;

    String kodeRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_detail_permintaan_petugas
        );

        recyclerBarang =
                findViewById(R.id.recyclerBarang);

        setContentView(
                R.layout.activity_detail_permintaan_petugas
        );

        btnBack = findViewById(R.id.btnBack);
        btnTolak = findViewById(R.id.btnTolak);
        btnSetujui = findViewById(R.id.btnSetujui);

        txtKodeRequest = findViewById(R.id.txtKodeRequest);
        txtStatus = findViewById(R.id.txtStatus);
        txtTotalBarang = findViewById(R.id.txtTotalBarang);
        
        txtUsername = findViewById(R.id.txtUsername);
        txtTanggal = findViewById(R.id.txtTanggal);
        txtIdBarang = findViewById(R.id.txtIdBarang);
        txtSku = findViewById(R.id.txtSku);
        txtJumlah = findViewById(R.id.txtJumlah);
        txtNamaBarang = findViewById(R.id.txtNamaBarang);
        txtAksiPetugas = findViewById(R.id.txtAksiPetugas);
        txtKeterangan = findViewById(R.id.txtKeterangan);
        txtStok = findViewById(R.id.txtStok);

        kodeRequest =
                getIntent().getStringExtra(
                        "kode_request"
                );

        String status =
                getIntent().getStringExtra(
                        "status"
                );

        String totalBarang =
                getIntent().getStringExtra(
                        "total_barang"
                );

        txtKodeRequest.setText(
                "Kode Request : " + kodeRequest
        );

        txtStatus.setText(
                "Status : " + status
        );

        txtTotalBarang.setText(
                "Total Barang : " + totalBarang
        );

        loadDetailRequest(kodeRequest);

        btnBack.setOnClickListener(
                v -> finish()
        );

        btnSetujui.setOnClickListener(v -> {

            if (detailRequestList == null
                    || detailRequestList.isEmpty()) {

                Toast.makeText(
                        this,
                        "Data request belum dimuat",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            RequestBarang item =
                    detailRequestList.get(0);

            ApiService api =
                    ApiClient.getClient()
                            .create(ApiService.class);

            api.setujuiRequest(
                    item.getId_request()
            ).enqueue(
                    new Callback<DefaultResponse>() {

                        @Override
                        public void onResponse(
                                Call<DefaultResponse> call,
                                Response<DefaultResponse> response) {

                            Intent intent =
                                    new Intent(
                                            DetailPermintaanPetugasActivity.this,
                                            ProsesPengeluaranBarangActivity.class
                                    );

                            intent.putExtra(
                                    "id_request",
                                    item.getId_request()
                            );

                            intent.putExtra(
                                    "id_barang",
                                    item.getId_barang()
                            );

                            intent.putExtra(
                                    "nama_barang",
                                    item.getNama_barang()
                            );

                            intent.putExtra(
                                    "jumlah",
                                    item.getJumlah()
                            );

                            intent.putExtra(
                                    "username",
                                    item.getUsername()
                            );
                            
                            intent.putExtra(
                                    "stok",
                                    item.getStok()
                            );

                            startActivity(intent);
                        }

                        @Override
                        public void onFailure(
                                Call<DefaultResponse> call,
                                Throwable t) {

                            Toast.makeText(
                                    DetailPermintaanPetugasActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
        });

        btnTolak.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DetailPermintaanPetugasActivity.this,
                            TolakPermintaanActivity.class
                    );

            intent.putExtra(
                    "id_request",
                    detailRequestList != null
                            && !detailRequestList.isEmpty()
                            ? detailRequestList.get(0).getId_request()
                            : kodeRequest
            );

            startActivity(intent);
        });
    }

    private void loadDetailRequest(
            String kodeRequest) {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getDetailRequest(
                kodeRequest
        ).enqueue(
                new Callback<List<RequestBarang>>() {

                    @Override
                    public void onResponse(
                            Call<List<RequestBarang>> call,
                            Response<List<RequestBarang>> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && !response.body().isEmpty()) {

                            detailRequestList =
                                    response.body();

                            DetailBarangAdapter adapter =
                                    new DetailBarangAdapter(
                                            detailRequestList
                                    );

                            recyclerBarang.setAdapter(
                                    adapter
                            );
                            
                            RequestBarang firstItem = detailRequestList.get(0);
                            
                            if (txtUsername != null) txtUsername.setText(firstItem.getUsername());
                            if (txtTanggal != null) txtTanggal.setText(firstItem.getTanggal());
                            if (txtIdBarang != null) txtIdBarang.setText(firstItem.getId_barang());
                            if (txtJumlah != null) txtJumlah.setText(firstItem.getJumlah() + " pcs");
                            if (txtNamaBarang != null) txtNamaBarang.setText(firstItem.getNama_barang());
                            if (txtAksiPetugas != null) txtAksiPetugas.setText("Menunggu Persetujuan");
                            if (txtKeterangan != null) txtKeterangan.setText(firstItem.getKeterangan() != null ? firstItem.getKeterangan() : "-");
                            if (txtStok != null) txtStok.setText(firstItem.getStok() != null ? firstItem.getStok() : "0");
                            if (txtSku != null) txtSku.setText(firstItem.getSku() != null ? firstItem.getSku() : "-");
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<RequestBarang>> call,
                            Throwable t) {

                        Toast.makeText(
                                DetailPermintaanPetugasActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }
}