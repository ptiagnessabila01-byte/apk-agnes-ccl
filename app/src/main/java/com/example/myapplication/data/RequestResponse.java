package com.example.myapplication.data;

import java.util.List;

public class RequestResponse {

    private boolean status;
    private String message;
    private List<RequestBarang> data;

    public boolean isStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public List<RequestBarang> getData() {
        return data;
    }
}