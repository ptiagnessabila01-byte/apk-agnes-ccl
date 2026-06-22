package com.example.myapplication.data;

import com.google.gson.annotations.SerializedName;

public class PesananSelesaiResponse {

    @SerializedName("status")
    private String status;

    @SerializedName("tanggal_diterima")
    private String tanggalDiterima;

    @SerializedName("penerima")
    private String penerima;

    @SerializedName("jumlah_diterima")
    private String jumlahDiterima;

    @SerializedName("catatan")
    private String catatan;

    public String getStatus() { return status; }
    public String getTanggalDiterima() { return tanggalDiterima; }
    public String getPenerima() { return penerima; }
    public String getJumlahDiterima() { return jumlahDiterima; }
    public String getCatatan() { return catatan; }
}