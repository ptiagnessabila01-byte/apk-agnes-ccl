package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etUsername, etPassword;
    private MaterialButton btnLogin;
    private CardView layoutError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi View
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        layoutError = findViewById(R.id.layoutError);

        // Tombol Login
        btnLogin.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {

        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        layoutError.setVisibility(View.GONE);

        if (TextUtils.isEmpty(username)) {
            etUsername.setError("Username wajib diisi");
            etUsername.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password wajib diisi");
            etPassword.requestFocus();
            return;
        }

        SharedPreferences sp =
                getSharedPreferences("USER", MODE_PRIVATE);

        // ADMIN
        if (username.equals("admin")
                && password.equals("admin123")) {

            sp.edit()
                    .putString("id_user", "1")
                    .putString("username", "admin")
                    .putString("nama_lengkap", "Administrator")
                    .putString("role", "admin")
                    .apply();

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            DashboardAdminActivity.class
                    )
            );

            finish();
        }

        // GUDANG
        else if (username.equals("gudang")
                && password.equals("gudang123")) {

            sp.edit()
                    .putString("id_user", "2")
                    .putString("username", "gudang")
                    .putString("nama_lengkap", "Petugas Gudang")
                    .putString("role", "gudang")
                    .apply();

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            DashboardGudangActivity.class
                    )
            );

            finish();
        }

        // KARYAWAN
        else if (username.equals("karyawan")
                && password.equals("karyawan123")) {

            sp.edit()
                    .putString("id_user", "3")
                    .putString("username", "karyawan")
                    .putString("nama_lengkap", "Karyawan")
                    .putString("role", "karyawan")
                    .apply();

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            DashboardKaryawanActivity.class
                    )
            );

            finish();
        }

        // GAGAL LOGIN
        else {

            Animation shake =
                    AnimationUtils.loadAnimation(
                            this,
                            R.anim.shake
                    );

            etUsername.startAnimation(shake);
            etPassword.startAnimation(shake);

            layoutError.setVisibility(View.VISIBLE);

            Toast.makeText(
                    this,
                    "Username atau Password salah",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}