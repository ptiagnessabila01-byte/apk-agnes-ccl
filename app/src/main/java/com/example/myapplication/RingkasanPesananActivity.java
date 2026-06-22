package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RingkasanPesananActivity extends AppCompatActivity {

    TextView tvVendor, tvBarang, tvJumlah, tvPemesan, tvTanggal;
    Button btnKirim;
    TextView tvAlamatVendor;
    TextView tvEmail;
    TextView tvWa;
    TextView tvEstimasi;
    Button btnEdit;

    String vendor;
    String alamatVendor;
    String emailVendor;
    String waVendor;
    String barang;
    String jumlah;
    String pemesan;
    String alamatPemesan;
    String tanggalPesan;
    String estimasiKirim;
    String idBarang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ringkasan_pesanan);

        tvVendor = findViewById(R.id.tvVendor);
        tvBarang = findViewById(R.id.tvBarang);
        tvJumlah = findViewById(R.id.tvJumlah);
        tvPemesan = findViewById(R.id.tvPemesan);
        tvTanggal = findViewById(R.id.tvTanggal);
        tvAlamatVendor =
                findViewById(R.id.tvAlamatVendor);

        tvEmail =
                findViewById(R.id.tvEmail);

        tvWa =
                findViewById(R.id.tvWa);

        tvEstimasi =
                findViewById(R.id.tvEstimasi);

        btnKirim = findViewById(R.id.btnKirim);
        btnEdit = findViewById(R.id.btnEdit);

        vendor = getIntent().getStringExtra("vendor");
        alamatVendor = getIntent().getStringExtra("alamat_vendor");
        emailVendor = getIntent().getStringExtra("email_vendor");
        waVendor = getIntent().getStringExtra("wa_vendor");
        idBarang = getIntent().getStringExtra("id_barang");
        android.util.Log.d(
                "CEK_ID_BARANG",
                "idBarang = " + idBarang
        );


        barang = getIntent().getStringExtra("nama_barang");
        jumlah = getIntent().getStringExtra("jumlah");

        pemesan = getIntent().getStringExtra("pemesan");
        alamatPemesan = getIntent().getStringExtra("alamat_pemesan");

        android.util.Log.d(
                "PESANAN_DATA",
                "vendor = " + vendor +
                        "\nalamatVendor = " + alamatVendor +
                        "\nemailVendor = " + emailVendor +
                        "\nwaVendor = " + waVendor +
                        "\nalamatPemesan = " + alamatPemesan
        );

        tanggalPesan = getIntent().getStringExtra("tanggal_pesan");
        estimasiKirim = getIntent().getStringExtra("estimasi_kirim");

        tvVendor.setText(vendor);
        tvBarang.setText(barang);
        tvJumlah.setText(jumlah);
        tvPemesan.setText(pemesan);
        tvTanggal.setText(tanggalPesan);
        tvAlamatVendor.setText(alamatVendor);
        tvEmail.setText(emailVendor);
        tvWa.setText(waVendor);
        tvEstimasi.setText(estimasiKirim);

        btnEdit.setOnClickListener(v -> finish());
        btnKirim.setOnClickListener(v -> {

            btnKirim.setEnabled(false);

            simpanPesanan();
        });
    }

    private void simpanPesanan() {

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);



        android.util.Log.d(
                "PESANAN_KIRIM",
                "vendor=" + vendor +
                        "\nalamatVendor=" + alamatVendor +
                        "\nemailVendor=" + emailVendor +
                        "\nwaVendor=" + waVendor +
                        "\nidBarang=" + idBarang +
                        "\njumlah=" + jumlah +
                        "\npemesan=" + pemesan +
                        "\nalamatPemesan=" + alamatPemesan +
                        "\ntanggalPesan=" + tanggalPesan +
                        "\nestimasiKirim=" + estimasiKirim
        );

        Log.d("CEK_KIRIM",
                "vendor=" + vendor +
                        "\nidBarang=" + idBarang +
                        "\nbarang=" + barang +
                        "\njumlah=" + jumlah +
                        "\npemesan=" + pemesan);

        api.simpanPesanan(
                vendor,
                alamatVendor,
                emailVendor,
                waVendor,
                idBarang,
                jumlah,
                pemesan,
                alamatPemesan,
                tanggalPesan,
                estimasiKirim
        ).enqueue(new Callback<DefaultResponse>() {



            @Override
            public void onResponse(
                    Call<DefaultResponse> call,
                    Response<DefaultResponse> response) {

                Log.d(
                        "PESANAN_RESPONSE",
                        "HTTP CODE = " + response.code()
                );

                if(response.body() != null){

                    Log.d(
                            "PESANAN_RESPONSE",
                            "SUCCESS = " + response.body().isSuccess()
                    );

                    Log.d(
                            "PESANAN_RESPONSE",
                            "MESSAGE = " + response.body().getMessage()
                    );
                }

                if(response.isSuccessful()
                        && response.body() != null
                        && response.body().isSuccess()) {

                    String pesanText = "Halo " + vendor + ",\n\n" +
                            "Kami dari Gudang ingin melakukan pesanan barang dengan detail berikut:\n\n" +
                            "Nama Barang: " + barang + "\n" +
                            "Jumlah: " + jumlah + "\n" +
                            "Tanggal Pesan: " + tanggalPesan + "\n" +
                            "Estimasi Kirim: " + estimasiKirim + "\n\n" +
                            "Alamat Pengiriman:\n" + alamatPemesan + "\n\n" +
                            "Pemesan:\n" + pemesan + "\n\n" +
                            "Mohon segera diproses. Terima kasih.";

                    tampilkanPilihanKirim(pesanText);

                } else {

                    btnKirim.setEnabled(true);

                    Toast.makeText(
                            RingkasanPesananActivity.this,
                            response.body() != null
                                    ? response.body().getMessage()
                                    : "Gagal menyimpan pesanan",
                            Toast.LENGTH_LONG
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    Call<DefaultResponse> call,
                    Throwable t) {

                android.util.Log.e(
                        "RETROFIT_ERROR",
                        t.toString()
                );

                Toast.makeText(
                        RingkasanPesananActivity.this,
                        t.toString(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    private void tampilkanPilihanKirim(String pesanText) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Pesanan Berhasil");
        builder.setMessage("Pesanan telah disimpan. Ingin meneruskan detail pesanan ke vendor via WA atau Email?");

        builder.setPositiveButton("WhatsApp", (dialog, which) -> {
            pindahKeBerhasil("whatsapp", pesanText);
        });

        builder.setNegativeButton("Email", (dialog, which) -> {
            pindahKeBerhasil("email", pesanText);
        });

        builder.setNeutralButton("Nanti Saja", (dialog, which) -> {
            pindahKeBerhasil("none", pesanText);
        });

        builder.setCancelable(false);
        builder.show();
    }

    private void pindahKeBerhasil(String action, String pesanText) {
        Intent intent = new Intent(RingkasanPesananActivity.this, PesananBerhasilActivity.class);
        intent.putExtra("action", action);
        intent.putExtra("pesanText", pesanText);
        intent.putExtra("waVendor", waVendor);
        intent.putExtra("emailVendor", emailVendor);
        startActivity(intent);
        finish();
    }
}