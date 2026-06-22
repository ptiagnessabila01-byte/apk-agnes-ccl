package com.example.myapplication.data;

import com.google.gson.annotations.SerializedName;

public class Pesanan {

    @SerializedName("id_pesanan")
    private String id_pesanan;

    @SerializedName("vendor")
    private String vendor;

    @SerializedName("alamat_vendor")
    private String alamat_vendor;

    @SerializedName("email_vendor")
    private String email_vendor;

    @SerializedName("wa_vendor")
    private String wa_vendor;

    @SerializedName("id_barang")
    private String id_barang;

    @SerializedName("jumlah")
    private String jumlah;

    @SerializedName("pemesan")
    private String pemesan;

    @SerializedName("alamat_pemesan")
    private String alamat_pemesan;

    @SerializedName("tanggal_pesan")
    private String tanggal_pesan;

    @SerializedName("estimasi_kirim")
    private String estimasi_kirim;

    @SerializedName("status")
    private String status;

    @SerializedName("nama_barang")
    private String nama_barang;

    public String getNama_barang() {
        return nama_barang;
    }

    public void setStatus(String status) {
        this.status = status;
    }



    public String getId_pesanan() {
        return id_pesanan;
    }

    public String getVendor() {
        return vendor;
    }

    public String getAlamat_vendor() {
        return alamat_vendor;
    }

    public String getEmail_vendor() {
        return email_vendor;
    }

    public String getWa_vendor() {
        return wa_vendor;
    }

    public String getId_barang() {
        return id_barang;
    }

    public String getJumlah() {
        return jumlah;
    }

    public String getPemesan() {
        return pemesan;
    }

    public String getAlamat_pemesan() {
        return alamat_pemesan;
    }

    public String getTanggal_pesan() {
        return tanggal_pesan;
    }

    public String getEstimasi_kirim() {
        return estimasi_kirim;
    }

    public String getStatus() {
        return status;
    }

}