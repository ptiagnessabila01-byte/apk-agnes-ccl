package com.example.myapplication;
import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.RequestBarang;
import com.google.android.material.button.MaterialButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailPermintaanActivity
        extends AppCompatActivity {

    private ImageView btnBack;
    private MaterialButton btnKembaliDashboard;

    private TextView tvRequestNumber;
    private TextView tvNamaBarang;
    private TextView tvJumlah;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(
                R.layout.activity_detail_permintaan
        );

        initView();
        setupAnimation();
        setupAction();

        String kodeRequest =
                getIntent().getStringExtra(
                        "kode_request"
                );

        if (kodeRequest != null) {

            tvRequestNumber.setText(
                    kodeRequest
            );

            loadDetailRequest(
                    kodeRequest
            );
        }
    }

    private void initView() {

        btnBack =
                findViewById(R.id.btnBack);

        btnKembaliDashboard =
                findViewById(R.id.btnRequestBaru);

        tvRequestNumber =
                findViewById(R.id.tvRequestNumber);

        tvNamaBarang =
                findViewById(R.id.tvNamaBarang);

        tvJumlah =
                findViewById(R.id.tvJumlah);

        tvStatus =
                findViewById(R.id.tvStatus);
    }

    private void setupAnimation() {

        Animation fade =
                AnimationUtils.loadAnimation(
                        this,
                        android.R.anim.fade_in
                );

        btnKembaliDashboard.startAnimation(
                fade
        );
    }

    private void setupAction() {

        btnBack.setOnClickListener(v -> {

            finish();

        });

        btnKembaliDashboard.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DetailPermintaanActivity.this,
                            DashboardGudangActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
                            | Intent.FLAG_ACTIVITY_NEW_TASK
            );

            startActivity(intent);

            finish();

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
                                && response.body().size() > 0) {

                            RequestBarang item =
                                    response.body().get(0);

                            tvNamaBarang.setText(
                                    item.getNama_barang()
                            );

                            tvJumlah.setText(
                                    item.getJumlah()
                            );

                            tvStatus.setText(
                                    item.getStatus()
                            );

                        } else {

                            Toast.makeText(
                                    DetailPermintaanActivity.this,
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
                                DetailPermintaanActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }
}