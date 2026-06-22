package com.example.myapplication;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NotifikasiKosongActivity extends AppCompatActivity {

    ImageView btnBack, btnMore;
    Button btnRefresh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifikasi_kosong);

        btnBack = findViewById(R.id.btnBack);
        btnMore = findViewById(R.id.btnMore);
        btnRefresh = findViewById(R.id.btnRefresh);

        btnBack.setOnClickListener(v -> finish());

        btnMore.setOnClickListener(v ->
                Toast.makeText(this, "Menu lainnya", Toast.LENGTH_SHORT).show()
        );

        btnRefresh.setOnClickListener(v -> {

            ObjectAnimator rotate =
                    ObjectAnimator.ofFloat(btnRefresh, "rotation", 0f, 360f);

            rotate.setDuration(700);
            rotate.start();

            Toast.makeText(this,
                    "Halaman diperbarui",
                    Toast.LENGTH_SHORT).show();
        });
    }
}