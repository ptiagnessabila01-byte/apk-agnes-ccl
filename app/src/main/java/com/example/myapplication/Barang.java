package com.example.myapplication;

public class Barang {

    private String id_barang;
    private String nama_barang;
    private String satuan;
    private String tanggal_masuk;

    private String opening_balance_qty;
    private String qty_received;
    private String qty_issued;
    private String stock_balance_qty;

    public Barang() {
    }

    public Barang(
            String id_barang,
            String nama_barang,
            String satuan,
            String tanggal_masuk,
            String opening_balance_qty,
            String qty_received,
            String qty_issued,
            String stock_balance_qty) {

        this.id_barang = id_barang;
        this.nama_barang = nama_barang;
        this.satuan = satuan;
        this.tanggal_masuk = tanggal_masuk;
        this.opening_balance_qty = opening_balance_qty;
        this.qty_received = qty_received;
        this.qty_issued = qty_issued;
        this.stock_balance_qty = stock_balance_qty;
    }

    public String getId_barang() {
        return id_barang;
    }

    public String getNama_barang() {
        return nama_barang;
    }

    public String getSatuan() {
        return satuan;
    }

    public String getTanggal_masuk() {
        return tanggal_masuk;
    }

    public String getOpening_balance_qty() {
        return opening_balance_qty;
    }

    public String getQty_received() {
        return qty_received;
    }

    public String getQty_issued() {
        return qty_issued;
    }

    public String getStock_balance_qty() {
        return stock_balance_qty;
    }

    public String getStok() {
        return stock_balance_qty;
    }

    @Override
    public String toString() {

        if(nama_barang == null){
            return "";
        }

        return nama_barang.replace(";", " | ");
    }

    public String getKategori() {

        if(nama_barang == null)
            return "";

        String[] data = nama_barang.split(";");

        if(data.length > 0)
            return data[0];

        return nama_barang;
    }

    public String getMerk() {

        if(nama_barang == null)
            return "";

        String[] data = nama_barang.split(";");

        if(data.length > 1)
            return data[1];

        return "";
    }

    public String getSpesifikasi() {

        if(nama_barang == null)
            return "";

        String[] data = nama_barang.split(";");

        if(data.length > 2)
            return data[2];

        return "";
    }


}