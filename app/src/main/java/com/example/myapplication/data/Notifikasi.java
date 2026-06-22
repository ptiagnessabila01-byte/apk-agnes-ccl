package com.example.myapplication.data;

import com.google.gson.annotations.SerializedName;

public class Notifikasi {

    @SerializedName("id_request")
    private String id_request;

    @SerializedName("nama_barang")
    private String nama_barang;

    @SerializedName("status")
    private String status;

    @SerializedName("tanggal_pengajuan")
    private String tanggal;

    @SerializedName("kode_request")
    private String kode_request;

    public String getId_request() {
        return id_request;
    }

    public String getNama_barang() {
        return nama_barang;
    }

    public String getStatus() {
        return status;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getKode_request() {
        return kode_request;
    }
}