package com.example.myapplication.data;

import com.google.gson.annotations.SerializedName;

public class RequestBarang {

    @SerializedName("id_request")
    private String id_request;

    @SerializedName("id_barang")
    private String id_barang;

    @SerializedName("username")
    private String username;

    @SerializedName("nama_barang")
    private String nama_barang;

    @SerializedName("jumlah")
    private String jumlah;

    @SerializedName("status")
    private String status;

    @SerializedName("tanggal")
    private String tanggal;

    @SerializedName("kode_request")
    private String kode_request;

    @SerializedName("total_barang")
    private String total_barang;

    public String getKode_request() {
        return kode_request;
    }

    public String getTotal_barang() {
        return total_barang;
    }

    private String stok;

    private String keterangan;
    private String sku;

    public String getId_request() {
        return id_request;
    }

    public String getId_barang() {
        return id_barang;
    }

    public String getUsername() {
        return username;
    }

    public String getNama_barang() {
        return nama_barang;
    }

    public String getJumlah() {
        return jumlah;
    }

    public String getStatus() {
        return status;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getStok() { return stok; }

    public String getSku() { return sku; }

    public String getKeterangan() { return keterangan; }
}