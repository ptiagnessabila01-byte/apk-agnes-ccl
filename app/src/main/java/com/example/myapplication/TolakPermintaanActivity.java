package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.api.ApiClient;
import com.example.myapplication.api.ApiService;
import com.example.myapplication.data.DefaultResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class TolakPermintaanActivity
        extends AppCompatActivity {

    RadioGroup radioGroup;
    RadioButton rbLainnya;

    EditText etKeterangan;

    TextView tvPreview;
    TextView tvHeader;
    TextView tvNamaBarang;
    TextView tvTanggal;

    Button btnTolak;
    Button btnBatal;

    String namaBarang;
    String idRequest;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(
                R.layout.activity_tolak_permintaan
        );

        idRequest =
                getIntent().getStringExtra(
                        "id_request"
                );

        radioGroup = findViewById(R.id.radioGroup);
        rbLainnya = findViewById(R.id.rbLainnya);
        etKeterangan = findViewById(R.id.etKeterangan);
        tvPreview = findViewById(R.id.tvPreview);

        btnTolak = findViewById(R.id.btnTolak);
        btnBatal = findViewById(R.id.btnBatal);
        tvHeader =
                findViewById(R.id.tvHeader);

        tvNamaBarang =
                findViewById(R.id.tvNamaBarang);

        tvTanggal =
                findViewById(R.id.tvTanggal);

        String namaBarang =
                getIntent().getStringExtra(
                        "nama_barang"
                );

        String jumlah =
                getIntent().getStringExtra(
                        "jumlah"
                );

        String username =
                getIntent().getStringExtra(
                        "username"
                );

        String tanggal =
                getIntent().getStringExtra(
                        "tanggal"
                );

        tvHeader.setText(
                username
                        + " - "
                        + namaBarang
                        + " ("
                        + jumlah
                        + " pcs)"
        );

        tvNamaBarang.setText(
                namaBarang
        );

        tvTanggal.setText(
                tanggal
        );

        radioGroup.setOnCheckedChangeListener(
                (group, checkedId) -> {

                    RadioButton radioButton =
                            findViewById(checkedId);

                    if (radioButton != null) {

                        String alasan =
                                radioButton.getText()
                                        .toString();

                        tvPreview.setText(
                                "❌ Permintaan "
                                        + namaBarang
                                        + " ditolak.\nAlasan : "
                                        + alasan
                        );
                    }
                });

        etKeterangan.addTextChangedListener(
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

                        if (rbLainnya.isChecked()) {

                            tvPreview.setText(
                                    "❌ Permintaan "
                                            + namaBarang
                                            + " ditolak.\nAlasan: "
                                            + s.toString()
                            );
                        }
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {

                    }
                });

        btnTolak.setOnClickListener(v -> {

            String finalAlasan = "";
            int checkedId = radioGroup.getCheckedRadioButtonId();
            if (checkedId != -1) {
                RadioButton rb = findViewById(checkedId);
                if (rb.getId() == R.id.rbLainnya) {
                    finalAlasan = etKeterangan.getText().toString();
                } else {
                    finalAlasan = rb.getText().toString();
                }
            }
            
            final String alasanPenolakan = finalAlasan;

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(
                            TolakPermintaanActivity.this
                    );

            builder.setTitle("Konfirmasi");

            builder.setMessage(
                    "Yakin ingin menolak permintaan ini?"
            );

            builder.setPositiveButton(
                    "Ya",
                    (dialog, which) -> {

                        ApiService api =
                                ApiClient.getClient()
                                        .create(ApiService.class);

                        api.tolakRequest(idRequest, alasanPenolakan)
                                .enqueue(
                                        new Callback<DefaultResponse>() {

                                            @Override
                                            public void onResponse(
                                                    Call<DefaultResponse> call,
                                                    Response<DefaultResponse> response) {

                                                Toast.makeText(
                                                        TolakPermintaanActivity.this,
                                                        "Permintaan ditolak",
                                                        Toast.LENGTH_SHORT
                                                ).show();

                                                finish();
                                            }

                                            @Override
                                            public void onFailure(
                                                    Call<DefaultResponse> call,
                                                    Throwable t) {

                                                Toast.makeText(
                                                        TolakPermintaanActivity.this,
                                                        t.getMessage(),
                                                        Toast.LENGTH_LONG
                                                ).show();
                                            }
                                        });
                    });

            builder.setNegativeButton(
                    "Batal",
                    null
            );

            builder.show();
        });

        btnBatal.setOnClickListener(
                v -> finish()
        );
    }
}