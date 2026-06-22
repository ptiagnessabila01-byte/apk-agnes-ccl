package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.Environment;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import android.net.Uri;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.io.File;
import java.io.FileOutputStream;

public class DetailPesananSelesaiActivity extends AppCompatActivity {

    ImageView btnBack;

    MaterialButton btnPrint;
    MaterialButton btnDashboard;

    TextView tvStatus;
    TextView tvTanggal;
    TextView tvPenerima;
    TextView tvJumlah;
    TextView tvCatatan;

    TextView tvVendor;
    TextView tvNamaBarang;
    TextView tvJumlahPesanan;
    TextView tvTanggalPesan;

    private java.util.List<Uri> fotoUris = new java.util.ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_pesanan_selesai);

        tvStatus = findViewById(R.id.tvStatus);
        tvTanggal = findViewById(R.id.tvTanggalDiterima);
        tvPenerima = findViewById(R.id.tvPenerima);
        tvJumlah = findViewById(R.id.tvJumlah);
        tvCatatan = findViewById(R.id.tvCatatan);
        tvVendor = findViewById(R.id.tvVendor);
        tvNamaBarang = findViewById(R.id.tvNamaBarang);
        tvJumlahPesanan = findViewById(R.id.tvJumlahPesanan);
        tvTanggalPesan = findViewById(R.id.tvTanggalPesan);

        ImageView imgBukti1 = findViewById(R.id.imgBukti1);
        ImageView imgBukti2 = findViewById(R.id.imgBukti2);
        ImageView imgBukti3 = findViewById(R.id.imgBukti3);

        btnPrint = findViewById(R.id.btnPrint);
        btnDashboard = findViewById(R.id.btnDashboard);

        String tanggal =
                getIntent().getStringExtra("tanggal");

        String penerima =
                getIntent().getStringExtra("penerima");

        String jumlah =
                getIntent().getStringExtra("jumlah");

        String catatan =
                getIntent().getStringExtra("catatan");

        String vendor = getIntent().getStringExtra("vendor");
        String namaBarang = getIntent().getStringExtra("nama_barang");
        String jumlahPesanan = getIntent().getStringExtra("jumlah_pesanan");
        String tanggalPesan = getIntent().getStringExtra("tanggal_pesan");

        int jumlahFoto = getIntent().getIntExtra("jumlah_foto", 0);
        for (int i = 0; i < jumlahFoto; i++) {
            String uriStr = getIntent().getStringExtra("foto_" + i);
            if (uriStr != null) {
                Uri uri = Uri.parse(uriStr);
                fotoUris.add(uri);
                if (i == 0 && imgBukti1 != null) { imgBukti1.setImageURI(uri); imgBukti1.setVisibility(android.view.View.VISIBLE); }
                if (i == 1 && imgBukti2 != null) { imgBukti2.setImageURI(uri); imgBukti2.setVisibility(android.view.View.VISIBLE); }
                if (i == 2 && imgBukti3 != null) { imgBukti3.setImageURI(uri); imgBukti3.setVisibility(android.view.View.VISIBLE); }
            }
        }

        if (tvStatus != null) {
            tvStatus.setText("TELAH DITERIMA");
        }

        if (tanggal != null) {
            tvTanggal.setText(tanggal);
        }

        if (penerima != null) {
            tvPenerima.setText(penerima);
        }

        if (jumlah != null) {
            tvJumlah.setText(jumlah);
        }

        if (catatan != null) {
            tvCatatan.setText(catatan);
        }

        if (vendor != null) tvVendor.setText(vendor);
        if (namaBarang != null) tvNamaBarang.setText(namaBarang);
        if (jumlahPesanan != null) tvJumlahPesanan.setText(jumlahPesanan);
        if (tanggalPesan != null) tvTanggalPesan.setText(tanggalPesan);

        btnPrint.setOnClickListener(v -> generatePdf());

        btnDashboard.setOnClickListener(v -> {

            SharedPreferences sp =
                    getSharedPreferences("USER", MODE_PRIVATE);

            String role =
                    sp.getString("role", "");

            Intent intent;

            if (role.equals("admin")) {

                intent = new Intent(
                        DetailPesananSelesaiActivity.this,
                        DashboardAdminActivity.class
                );

            } else if (role.equals("gudang")) {

                intent = new Intent(
                        DetailPesananSelesaiActivity.this,
                        DashboardGudangActivity.class
                );

            } else if (role.equals("karyawan")) {

                intent = new Intent(
                        DetailPesananSelesaiActivity.this,
                        DashboardKaryawanActivity.class
                );

            } else {

                intent = new Intent(
                        DetailPesananSelesaiActivity.this,
                        LoginActivity.class
                );
            }

            startActivity(intent);
            finish();
        });
    }

    private void generatePdf() {

        PdfDocument pdfDocument =
                new PdfDocument();

        Paint paint =
                new Paint();

        PdfDocument.PageInfo pageInfo =
                new PdfDocument.PageInfo.Builder(
                        595,
                        842,
                        1
                ).create();

        PdfDocument.Page page =
                pdfDocument.startPage(pageInfo);

        page.getCanvas().drawText(
                "DETAIL PESANAN SELESAI",
                180,
                50,
                paint
        );

        page.getCanvas().drawText(
                "Vendor : " + tvVendor.getText(),
                50,
                100,
                paint
        );

        page.getCanvas().drawText(
                "Nama Barang : " + tvNamaBarang.getText(),
                50,
                140,
                paint
        );

        page.getCanvas().drawText(
                "Tgl Pesan : " + tvTanggalPesan.getText(),
                50,
                180,
                paint
        );

        page.getCanvas().drawText(
                "Jml Pesanan : " + tvJumlahPesanan.getText(),
                50,
                220,
                paint
        );

        page.getCanvas().drawText(
                "Tanggal Diterima : " + tvTanggal.getText(),
                50,
                260,
                paint
        );

        page.getCanvas().drawText(
                "Penerima : " + tvPenerima.getText(),
                50,
                300,
                paint
        );

        page.getCanvas().drawText(
                "Jml Diterima : " + tvJumlah.getText(),
                50,
                340,
                paint
        );

        page.getCanvas().drawText(
                "Catatan : " + tvCatatan.getText(),
                50,
                380,
                paint
        );

        page.getCanvas().drawText(
                "Bukti Scan :",
                50,
                420,
                paint
        );

        int imgY = 440;
        for (int i = 0; i < fotoUris.size(); i++) {
            try {
                android.graphics.Bitmap bitmap = android.provider.MediaStore.Images.Media.getBitmap(this.getContentResolver(), fotoUris.get(i));
                int scaledWidth = 150;
                int scaledHeight = (bitmap.getHeight() * scaledWidth) / bitmap.getWidth();
                android.graphics.Bitmap scaledBitmap = android.graphics.Bitmap.createScaledBitmap(bitmap, scaledWidth, scaledHeight, false);
                page.getCanvas().drawBitmap(scaledBitmap, 50 + (i * 160), imgY, paint);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        pdfDocument.finishPage(page);

        try {

            File file =
                    new File(
                            getExternalFilesDir(
                                    Environment.DIRECTORY_DOCUMENTS
                            ),
                            "Detail_Pesanan.pdf"
                    );

            pdfDocument.writeTo(
                    new FileOutputStream(file)
            );

            Toast.makeText(
                    this,
                    "PDF berhasil disimpan",
                    Toast.LENGTH_SHORT
            ).show();

            Uri uri =
                    FileProvider.getUriForFile(
                            this,
                            getPackageName() + ".provider",
                            file
                    );

            Intent intent =
                    new Intent(Intent.ACTION_VIEW);

            intent.setDataAndType(
                    uri,
                    "application/pdf"
            );

            intent.addFlags(
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
            );

            startActivity(
                    Intent.createChooser(
                            intent,
                            "Buka PDF"
                    )
            );

        } catch (Exception e) {

            e.printStackTrace();

            Toast.makeText(
                    this,
                    "Gagal membuat PDF",
                    Toast.LENGTH_SHORT
            ).show();
        }

        pdfDocument.close();
    }
}