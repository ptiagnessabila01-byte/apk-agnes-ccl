package com.example.myapplication.data;

public class DetailPenerimaanResponse {

    private String id_penerimaan;
    private String tanggal_diterima;
    private String penerima;
    private String jumlah_diterima;
    private String catatan;

    public String getTanggal_diterima() {
        return tanggal_diterima;
    }

    public String getPenerima() {
        return penerima;
    }

    public String getJumlah_diterima() {
        return jumlah_diterima;
    }

    public String getCatatan() {
        return catatan;
    }
}