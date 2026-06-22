package com.example.myapplication.data;

import com.google.gson.annotations.SerializedName;

public class DashboardGudangResponse {

    @SerializedName("request_pending")
    private String request_pending;

    @SerializedName("jumlah_barang")
    private String jumlah_barang;

    @SerializedName("stok_menipis")
    private String stok_menipis;

    @SerializedName("request_baru")
    private String request_baru;

    @SerializedName("slow_moving")
    private String slow_moving;

    @SerializedName("pesanan_aktif")
    private String pesanan_aktif;

    public String getRequest_pending() {
        return request_pending;
    }

    public String getJumlah_barang() {
        return jumlah_barang;
    }

    public String getStok_menipis() {
        return stok_menipis;
    }

    public String getRequest_baru() {
        return request_baru;
    }

    public String getSlow_moving() {
        return slow_moving;
    }

    public String getPesanan_aktif() {
        return pesanan_aktif;
    }
}