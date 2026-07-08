    package com.example.myapplication;

    import android.app.DatePickerDialog;
    import android.content.Intent;
    import android.os.Bundle;
    import android.widget.ArrayAdapter;
    import android.widget.ImageButton;
    import android.widget.ImageView;
    import android.widget.Spinner;
    import android.widget.TextView;
    import android.widget.Toast;
    import android.widget.EditText;
    import java.util.List;
    import android.widget.AdapterView;
    import android.view.View;

    import androidx.appcompat.app.AppCompatActivity;

    import com.example.myapplication.api.ApiClient;
    import com.example.myapplication.api.ApiService;
    import com.example.myapplication.data.CartItem;
    import com.google.android.material.button.MaterialButton;

    import java.util.ArrayList;
    import java.util.Calendar;

    import retrofit2.Call;
    import retrofit2.Callback;
    import retrofit2.Response;

    public class PengajuanBarangActivity extends AppCompatActivity {

        MaterialButton btnLanjut, btnKembalikaryawan;

        Spinner spBarang;
        Spinner spJenisBarang;
        Spinner spPengaju;


        EditText etJumlah,
                etTanggal;


        ImageButton btnPlus,
                btnMinus;

        ImageView btnBack;

        TextView tvNamaBarang,
                tvStok;

        int stokTersedia = 0;
        int jumlah = 1;

        ArrayList<Barang> listBarang =
                new ArrayList<>();
        ArrayList<Barang> listBarangFilter =
                new ArrayList<>();

        ArrayList<String> listJenisBarang =
                new ArrayList<>();

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_pengajuan_barang);

            btnLanjut =
                    findViewById(R.id.btnLanjut);

            btnKembalikaryawan =
                    findViewById(R.id.btnKembalikaryawan);

            spBarang =
                    findViewById(R.id.spBarang);

            etJumlah =
                    findViewById(R.id.etJumlah);

            etTanggal =
                    findViewById(R.id.etTanggal);

            spPengaju =
                    findViewById(R.id.spPengaju);


            btnPlus =
                    findViewById(R.id.btnPlus);

            btnMinus =
                    findViewById(R.id.btnMinus);

            btnBack =
                    findViewById(R.id.btnBack);

            tvNamaBarang =
                    findViewById(R.id.tvNamaBarang);

            spJenisBarang =
                    findViewById(R.id.spJenisBarang);

            tvStok =
                    findViewById(R.id.tvStok);

            spPengaju =
                    findViewById(R.id.spPengaju);

            etJumlah.setText("1");

            // Setup Pengaju Spinner
            ArrayList<String> listPengaju = new ArrayList<>();
            listPengaju.add("Pilih Nama Pengaju (Gudang)");
            listPengaju.add("Karyawan Gudang Utama");
            listPengaju.add("Karyawan Gudang Cabang 1");
            listPengaju.add("Karyawan Gudang Cabang 2");
            listPengaju.add("Karyawan Gudang Sparepart");
            listPengaju.add("Karyawan Gudang Bahan Baku");

            ArrayAdapter<String> adapterPengaju = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_spinner_item,
                    listPengaju
            );
            adapterPengaju.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spPengaju.setAdapter(adapterPengaju);

            loadSpinnerBarang();

            // DATE PICKER
            etTanggal.setOnClickListener(v -> {

                Calendar calendar =
                        Calendar.getInstance();

                DatePickerDialog dialog =
                        new DatePickerDialog(
                                this,
                                (view, year, month, day) -> {

                                    String tanggal =
                                            day + "/" +
                                                    (month + 1) +
                                                    "/" + year;

                                    etTanggal.setText(tanggal);

                                },
                                calendar.get(Calendar.YEAR),
                                calendar.get(Calendar.MONTH),
                                calendar.get(Calendar.DAY_OF_MONTH)
                        );

                dialog.show();

            });

            // PLUS
            btnPlus.setOnClickListener(v -> {

                if (jumlah + 1 <= stokTersedia) {

                    jumlah++;

                    etJumlah.setText(
                            String.valueOf(jumlah)
                    );

                } else {

                    Toast.makeText(
                            this,
                            "Jumlah melebihi stok tersedia",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });

            // MINUS
            btnMinus.setOnClickListener(v -> {

                if (jumlah > 1) {

                    jumlah--;

                    etJumlah.setText(
                            String.valueOf(jumlah)
                    );

                }

            });

            // BACK
            btnBack.setOnClickListener(v -> {

                startActivity(
                        new Intent(
                                this,
                                DashboardKaryawanActivity.class
                        )
                );

                finish();

            });

            btnKembalikaryawan.setOnClickListener(v -> {

                startActivity(
                        new Intent(
                                this,
                                DashboardKaryawanActivity.class
                        )
                );

                finish();

            });

            // LANJUT
            btnLanjut.setOnClickListener(v -> {

                if (etJumlah.getText()
                        .toString()
                        .trim()
                        .isEmpty()) {

                    etJumlah.setError(
                            "Jumlah wajib diisi"
                    );

                    return;
                }

                if (spBarang.getSelectedItem() == null) {

                    Toast.makeText(
                            this,
                            "Pilih barang terlebih dahulu",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                Barang barang =
                        (Barang)
                                spBarang.getSelectedItem();
                String idBarang =
                        barang.getId_barang();

                String namaBarang =
                        barang.getNama_barang();

                String jumlahBarang =
                        etJumlah.getText()
                                .toString();

                CartManager.cart.add(

                        new CartItem(
                                idBarang,
                                namaBarang,
                                jumlahBarang
                        )

                );

                Toast.makeText(
                        this,
                        namaBarang +
                                " ditambahkan ke keranjang",
                        Toast.LENGTH_SHORT
                ).show();

                startActivity(
                        new Intent(
                                this,
                                CheckoutRequestActivity.class
                        )
                );

            });

        }

        private void loadSpinnerBarang() {

            ApiService api =
                    ApiClient.getClient()
                            .create(ApiService.class);

            api.getBarang().enqueue(
                    new Callback<List<Barang>>() {

                        @Override
                        public void onResponse(
                                Call<List<Barang>> call,
                                Response<List<Barang>> response) {

                            if (response.isSuccessful()
                                    && response.body() != null) {

                                listBarang.clear();
                                listBarang.addAll(response.body());

                                loadJenisBarang();

                            } else {

                                Toast.makeText(
                                        PengajuanBarangActivity.this,
                                        "Data barang kosong",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }

                        @Override
                        public void onFailure(
                                Call<List<Barang>> call,
                                Throwable t) {

                            Toast.makeText(
                                    PengajuanBarangActivity.this,
                                    "Error : " + t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });

            spJenisBarang.setOnItemSelectedListener(
                    new AdapterView.OnItemSelectedListener() {

                        @Override
                        public void onItemSelected(
                                AdapterView<?> parent,
                                View view,
                                int position,
                                long id) {

                            String jenis =
                                    parent.getItemAtPosition(position)
                                            .toString();

                            filterBarangByJenis(jenis);
                        }

                        @Override
                        public void onNothingSelected(
                                AdapterView<?> parent) {

                        }
                    });
        }

        private void loadJenisBarang() {

            listJenisBarang.clear();

            listJenisBarang.add(
                    "Pilih Jenis Barang"
            );

            for (Barang barang : listBarang) {

                String jenis =
                        getJenisBarang(
                                barang.getNama_barang()
                        );

                if (!listJenisBarang.contains(jenis)) {

                    listJenisBarang.add(jenis);
                }
            }

            ArrayAdapter<String> adapter =
                    new ArrayAdapter<>(
                            this,
                            android.R.layout.simple_spinner_item,
                            listJenisBarang
                    );

            adapter.setDropDownViewResource(
                    android.R.layout.simple_spinner_dropdown_item
            );

            spJenisBarang.setAdapter(adapter);

            spBarang.setOnItemSelectedListener(
                    new AdapterView.OnItemSelectedListener() {

                        @Override
                        public void onItemSelected(
                                AdapterView<?> parent,
                                View view,
                                int position,
                                long id) {

                            Barang barang =
                                    listBarangFilter.get(position);

                            tvNamaBarang.setText(
                                    barang.getNama_barang()
                            );

                            try {

                                stokTersedia =
                                        (int) Double.parseDouble(
                                                barang.getStock_balance_qty()
                                        );

                            } catch (Exception e) {

                                stokTersedia = 0;
                            }

                            tvStok.setText(
                                    "Stok tersedia : "
                                            + stokTersedia
                                            + " "
                                            + barang.getSatuan()
                            );
                        }

                        @Override
                        public void onNothingSelected(
                                AdapterView<?> parent) {

                        }
                    });

        }

        private String getJenisBarang(
                String namaBarang) {

            if(namaBarang.contains(";")){

                return namaBarang
                        .split(";")[0]
                        .trim();
            }

            return namaBarang;
        }

        private void filterBarangByJenis(
                String jenis) {

            listBarangFilter.clear();

            if (jenis.equals(
                    "Pilih Jenis Barang")) {

                return;
            }

            for (Barang barang : listBarang) {

                String jenisBarang =
                        getJenisBarang(
                                barang.getNama_barang()
                        );

                if (jenisBarang.equalsIgnoreCase(jenis)) {

                    listBarangFilter.add(
                            barang
                    );
                }
            }

            ArrayAdapter<Barang> adapter =
                    new ArrayAdapter<>(
                            this,
                            android.R.layout.simple_spinner_item,
                            listBarangFilter
                    );

            adapter.setDropDownViewResource(
                    android.R.layout.simple_spinner_dropdown_item
            );

            spBarang.setAdapter(adapter);
        }

    }