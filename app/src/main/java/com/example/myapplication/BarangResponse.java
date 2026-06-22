package com.example.myapplication;

public class BarangResponse {

    private String id_barang;
    private String nama_barang;
    private String sku;
    private String kategori;
    private String satuan;
    private String tanggal_masuk;
    private String umur_barang;
    private String stok;

    public String getId_barang() {
        return id_barang;
    }

    public String getNama_barang() {
        return nama_barang;
    }

    public String getSku() {
        return sku;
    }

    public String getKategori() {
        return kategori;
    }

    public String getSatuan() {
        return satuan;
    }

    public String getTanggal_masuk() {
        return tanggal_masuk;
    }

    public String getUmur_barang() {
        return umur_barang;
    }

    public String getStok() {
        return stok;
    }

    @Override
    public String toString() {
        return nama_barang;
    }
}