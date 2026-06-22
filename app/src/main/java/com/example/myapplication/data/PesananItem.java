package com.example.myapplication.data;

public class PesananItem {

    private String idBarang;
    private String namaBarang;
    private String jumlah;

    public PesananItem(
            String idBarang,
            String namaBarang,
            String jumlah
    ) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.jumlah = jumlah;
    }

    public String getIdBarang() {
        return idBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public String getJumlah() {
        return jumlah;
    }
}