package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;



import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.LaporanInventory;
import com.example.myapplication.data.LaporanResponse;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LaporanInventoryActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    TextView tvTotalQty;
    TextView tvTotalTransaksi;
    TextView tvCardTransaksi;

    Spinner spStatus;
    EditText edtTanggalAwal;

    Button btnFilter;
    Button btnCetak;

    private List<LaporanInventory> laporanList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laporan_inventory);

        initViews();

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerView.setNestedScrollingEnabled(false);

        String[] status = {
                "semua",
                "pending",
                "disetujui",
                "ditolak"
        };

        ArrayAdapter<String> adapterStatus =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        status
                );

        spStatus.setAdapter(adapterStatus);

        // DATE PICKER
        edtTanggalAwal.setFocusable(false);

        edtTanggalAwal.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            DatePickerDialog dialog =
                    new DatePickerDialog(
                            this,
                            (view, year, month, day) -> {

                                String tanggal =
                                        String.format(
                                                Locale.getDefault(),
                                                "%04d-%02d-%02d",
                                                year,
                                                month + 1,
                                                day
                                        );

                                edtTanggalAwal.setText(tanggal);

                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                    );

            dialog.show();
        });

        btnFilter.setOnClickListener(v -> loadData());

        btnCetak.setOnClickListener(v -> {

            if (laporanList == null || laporanList.isEmpty()) {

                Toast.makeText(
                        this,
                        "Tidak ada data untuk dicetak",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            cetakPdf();
        });

        loadData();
    }

    private void initViews() {

        recyclerView = findViewById(R.id.recyclerView);

        tvTotalQty = findViewById(R.id.tvTotalQty);

        tvTotalTransaksi =
                findViewById(R.id.tvTotalTransaksi);

        tvCardTransaksi =
                findViewById(R.id.tvCardTransaksi);

        spStatus =
                findViewById(R.id.spStatus);

        edtTanggalAwal =
                findViewById(R.id.edtTanggalAwal);

        btnFilter =
                findViewById(R.id.btnFilter);

        btnCetak =
                findViewById(R.id.btnCetak);
    }

    private void loadData() {

        String status =
                spStatus.getSelectedItem().toString();

        String tanggal =
                edtTanggalAwal.getText()
                        .toString()
                        .trim();

        ApiService api =
                ApiClient.getClient()
                        .create(ApiService.class);

        api.getLaporanInventory(
                status,
                tanggal
        ).enqueue(new Callback<LaporanResponse>() {

            @Override
            public void onResponse(
                    Call<LaporanResponse> call,
                    Response<LaporanResponse> response
            ) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    laporanList =
                            response.body().getData();

                    if (laporanList != null) {

                        int totalQty = 0;

                        for (LaporanInventory item : laporanList) {

                            try {

                                totalQty += Integer.parseInt(
                                        item.getJumlah()
                                );

                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        tvTotalQty.setText(
                                totalQty + " pcs keluar"
                        );

                        tvTotalTransaksi.setText(
                                "Total : "
                                        + laporanList.size()
                                        + " transaksi"
                        );

                        tvCardTransaksi.setText(
                                laporanList.size()
                                        + " transaksi"
                        );

                        recyclerView.setAdapter(
                                new LaporanAdapter(
                                        laporanList
                                )
                        );

                    } else {

                        Toast.makeText(
                                LaporanInventoryActivity.this,
                                "Data kosong",
                                Toast.LENGTH_SHORT
                        ).show();
                    }

                } else {

                    Toast.makeText(
                            LaporanInventoryActivity.this,
                            "Response gagal",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    Call<LaporanResponse> call,
                    Throwable t
            ) {

                Toast.makeText(
                        LaporanInventoryActivity.this,
                        "Error : " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

                t.printStackTrace();
            }
        });
    }

    private void cetakPdf() {

        try {

            File file = new File(
                    getExternalFilesDir(null),
                    "Laporan_Inventory.pdf"
            );

            Document document = new Document();

            PdfWriter.getInstance(
                    document,
                    new FileOutputStream(file)
            );

            document.open();

            document.add(
                    new Paragraph("LAPORAN INVENTORY")
            );

            document.add(
                    new Paragraph("---------------------------")
            );

            for (LaporanInventory item : laporanList) {

                document.add(
                        new Paragraph(
                                "Barang : "
                                        + item.getNama_barang()
                        )
                );

                document.add(
                        new Paragraph(
                                "Jumlah : "
                                        + item.getJumlah()
                        )
                );

                document.add(
                        new Paragraph(
                                "Status : "
                                        + item.getStatus()
                        )
                );

                document.add(
                        new Paragraph(
                                "Tanggal : "
                                        + item.getTanggal()
                        )
                );

                document.add(
                        new Paragraph(" ")
                );
            }

            document.close();

            Uri uri = FileProvider.getUriForFile(
                    this,
                    getPackageName() + ".provider",
                    file
            );

            Intent shareIntent =
                    new Intent(Intent.ACTION_SEND);

            shareIntent.setType(
                    "application/pdf"
            );

            shareIntent.putExtra(
                    Intent.EXTRA_STREAM,
                    uri
            );

            shareIntent.addFlags(
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
            );

            startActivity(
                    Intent.createChooser(
                            shareIntent,
                            "Bagikan Laporan PDF"
                    )
            );

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();
        }
    }

}