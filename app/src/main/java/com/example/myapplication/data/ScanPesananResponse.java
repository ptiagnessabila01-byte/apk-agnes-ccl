package com.example.myapplication.data;

import com.google.gson.annotations.SerializedName;

/**
 * Response model untuk endpoint scan_terima_pesanan.php (GET).
 * Membungkus status, message, dan data pesanan yang ditemukan via QR scan.
 */
public class ScanPesananResponse {

    @SerializedName("status")
    private boolean status;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private Pesanan data;

    public boolean isStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Pesanan getData() {
        return data;
    }
}
