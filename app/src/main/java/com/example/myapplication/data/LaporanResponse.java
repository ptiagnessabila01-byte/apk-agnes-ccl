package com.example.myapplication.data;

import java.util.List;

public class LaporanResponse {

    private boolean success;
    private List<LaporanInventory> data;

    public boolean isSuccess() {
        return success;
    }

    public List<LaporanInventory> getData() {
        return data;
    }
}