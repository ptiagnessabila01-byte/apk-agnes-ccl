package com.example.myapplication.data;

public class TambahBarangResponse {

    private boolean success;
    private String message;
    private String id_barang;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getId_barang() {
        return id_barang;
    }
}