package com.example.myapplication;

import android.os.Bundle;

import org.json.JSONArray;
import org.json.JSONObject;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.ArrayList;

public class DaftarBarangActivity
        extends AppCompatActivity {

    RecyclerView recyclerView;

    ArrayList<Barang> list =
            new ArrayList<>();

    BarangAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daftar_barang);

        recyclerView =
                findViewById(R.id.recyclerBarang);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        adapter =
                new BarangAdapter(this, list);

        recyclerView.setAdapter(adapter);

        loadBarang();
    }

    private void loadBarang() {

        String url =
                "http://192.168.110.146/inventory_api/get_barang.php";

        RequestQueue queue =
                Volley.newRequestQueue(this);

        StringRequest request =
                new StringRequest(
                        Request.Method.GET,
                        url,

                        response -> {

                            try {

                                JSONArray array =
                                        new JSONArray(response);

                                list.clear();

                                for (int i = 0; i < array.length(); i++) {

                                    JSONObject obj =
                                            array.getJSONObject(i);

                                    Barang barang =
                                            new Barang(
                                                    obj.getString("id_barang"),
                                                    obj.getString("nama_barang"),
                                                    obj.getString("satuan"),
                                                    obj.getString("tanggal_masuk"),
                                                    obj.getString("opening_balance_qty"),
                                                    obj.getString("qty_received"),
                                                    obj.getString("qty_issued"),
                                                    obj.getString("stock_balance_qty")
                                            );

                                    list.add(barang);
                                }

                                adapter.notifyDataSetChanged();

                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        },

                        error -> {
                            error.printStackTrace();
                        });

        queue.add(request);
    }

}