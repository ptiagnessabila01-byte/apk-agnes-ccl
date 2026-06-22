package com.example.myapplication.data;

import com.google.gson.annotations.SerializedName;

public class DefaultResponse {

    @SerializedName("status")
    private boolean status;

    @SerializedName("message")
    private String message;

    public boolean isSuccess() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}