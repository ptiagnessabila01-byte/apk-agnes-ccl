package com.example.myapplication.data;

public class LaporanInventory {

    private String id_request;
    private String kode_request;
    private String id_user;
    private String id_barang;
    private String nama_barang;
    private String jumlah;
    private String status;
    private String tanggal;

    public String getId_request() {
        return id_request;
    }

    public String getKode_request() {
        return kode_request;
    }

    public String getId_user() {
        return id_user;
    }

    public String getId_barang() {
        return id_barang;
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
}