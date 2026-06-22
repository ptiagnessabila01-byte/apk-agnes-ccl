package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import org.json.JSONArray;
import org.json.JSONObject;
import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CheckoutRequestActivity
        extends AppCompatActivity {

    RecyclerView recyclerCheckout;

    MaterialButton btnTambahBarang;
    MaterialButton btnKirimPengajuan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(
                R.layout.activity_checkout_request
        );

        recyclerCheckout =
                findViewById(R.id.recyclerCheckout);

        btnTambahBarang =
                findViewById(R.id.btnTambahBarang);

        btnKirimPengajuan =
                findViewById(R.id.btnKirimPengajuan);

        recyclerCheckout.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerCheckout.setAdapter(
                new CheckoutAdapter(
                        CartManager.cart
                )
        );

        btnTambahBarang.setOnClickListener(v -> {

            finish();

        });

        btnKirimPengajuan.setOnClickListener(v -> {

            kirimPengajuan();

        });
    }

    private void kirimPengajuan() {

        try {

            JSONArray array =
                    new JSONArray();

            for (int i = 0;
                 i < CartManager.cart.size();
                 i++) {

                JSONObject obj =
                        new JSONObject();

                obj.put(
                        "id_barang",
                        CartManager.cart
                                .get(i)
                                .getIdBarang()
                );

                obj.put(
                        "jumlah",
                        CartManager.cart
                                .get(i)
                                .getJumlah()
                );

                array.put(obj);
            }

            String prefix = "";
            android.widget.CheckBox cbUrgent = findViewById(R.id.cbUrgent);
            if (cbUrgent != null && cbUrgent.isChecked()) {
                prefix = "URGENT_";
            }
            final String kodeRequest = prefix + "KR" + System.currentTimeMillis();

            SharedPreferences sp = getSharedPreferences("USER", MODE_PRIVATE);
            String idUser = sp.getString("id_user", "1");

            Log.d("CHECKOUT", "idUser=" + idUser
                    + " | kodeRequest=" + kodeRequest
                    + " | items=" + array.toString());

            ApiService api =
                    ApiClient.getClient()
                            .create(ApiService.class);

            api.checkoutRequest(
                    idUser,
                    kodeRequest,
                    array.toString()
            ).enqueue(
                    new Callback<DefaultResponse>() {

                        @Override
                        public void onResponse(
                                Call<DefaultResponse> call,
                                Response<DefaultResponse> response) {

                            Log.d("CHECKOUT", "HTTP=" + response.code()
                                    + " | body=" + (response.body() != null ? response.body().getMessage() : "null"));

                            if(response.isSuccessful()
                                    && response.body()!=null
                                    && response.body().isSuccess()) {

                                int totalItem = CartManager.cart.size();

                                int totalQty = 0;

                                for(int i = 0;
                                    i < CartManager.cart.size();
                                    i++) {

                                    totalQty += Integer.parseInt(
                                            CartManager.cart
                                                    .get(i)
                                                    .getJumlah()
                                    );
                                }

                                Intent intent =
                                        new Intent(
                                                CheckoutRequestActivity.this,
                                                RequestSuccesActivity.class
                                        );

                                intent.putExtra(
                                        "kode_request",
                                        kodeRequest
                                );

                                intent.putExtra(
                                        "total_item",
                                        totalItem
                                );

                                intent.putExtra(
                                        "total_qty",
                                        totalQty
                                );

                                intent.putExtra(
                                        "status",
                                        "Menunggu"
                                );

                                startActivity(intent);

                                recyclerCheckout.setAdapter(null);
                                CartManager.cart.clear();

                                finish();

                            } else {

                                Toast.makeText(
                                        CheckoutRequestActivity.this,
                                        "Gagal kirim",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }

                        @Override
                        public void onFailure(
                                Call<DefaultResponse> call,
                                Throwable t) {

                            Toast.makeText(
                                    CheckoutRequestActivity.this,
                                    t.toString(),
                                    Toast.LENGTH_LONG
                            ).show();

                            t.printStackTrace();
                        }
                    }
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
