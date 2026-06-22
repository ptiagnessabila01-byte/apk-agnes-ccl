package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.Pesanan;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DaftarPesananActivity
        extends AppCompatActivity {

//    MaterialButton btnTambahPesanan;

    RecyclerView recyclerPesanan;

    EditText edtCariPesanan;

    TextView tvTotalPesanan;
    TextView tvSedangDipesan;

    List<Pesanan> listPesanan = new ArrayList<>();

    PesananAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daftar_pesanan);

//        btnTambahPesanan =
//                findViewById(R.id.btnTambahPesanan);

        recyclerPesanan =
                findViewById(R.id.recyclerPesanan);

        edtCariPesanan =
                findViewById(R.id.edtCariPesanan);

        tvTotalPesanan =
                findViewById(R.id.tvTotalPesanan);

        tvSedangDipesan =
                findViewById(R.id.tvSedangDipesan);

        recyclerPesanan.setLayoutManager(
                new LinearLayoutManager(this)
        );

//        btnTambahPesanan.setOnClickListener(v -> {
//
//            startActivity(
//                    new Intent(
//                            DaftarPesananActivity.this,
//                            TambahPesananActivity.class
//                    )
//            );
//
//        });

        edtCariPesanan.addTextChangedListener(
                new TextWatcher() {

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

                        filterPesanan(
                                s.toString()
                        );
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {
                    }
                }
        );

        loadPesanan();
    }

    private void loadPesanan() {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getPesanan().enqueue(
                new Callback<List<Pesanan>>() {

                    @Override
                    public void onResponse(
                            Call<List<Pesanan>> call,
                            Response<List<Pesanan>> response) {

                        if(response.isSuccessful()
                                && response.body()!=null){

                            listPesanan =
                                    response.body();

                            adapter =
                                    new PesananAdapter(
                                            DaftarPesananActivity.this,
                                            listPesanan
                                    );

                            recyclerPesanan.setAdapter(
                                    adapter
                            );

                            tvTotalPesanan.setText(
                                    String.valueOf(
                                            listPesanan.size()
                                    )
                            );

                            int sedang = 0;

                            for(Pesanan p : listPesanan){

                                if(p.getStatus()!=null &&
                                        p.getStatus()
                                                .equalsIgnoreCase(
                                                        "sedang dipesan"
                                                )){

                                    sedang++;
                                }
                            }

                            tvSedangDipesan.setText(
                                    String.valueOf(sedang)
                            );
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<List<Pesanan>> call,
                            Throwable t) {

                        Toast.makeText(
                                DaftarPesananActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }

    private void filterPesanan(String keyword){

        List<Pesanan> filtered =
                new ArrayList<>();

        for(Pesanan p : listPesanan){

            if(p.getVendor()!=null &&
                    p.getVendor()
                            .toLowerCase()
                            .contains(
                                    keyword.toLowerCase()
                            )){

                filtered.add(p);
            }
        }

        recyclerPesanan.setAdapter(
                new PesananAdapter(
                        this,
                        filtered
                )
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadPesanan();
    }
}