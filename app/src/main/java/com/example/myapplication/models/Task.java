package com.example.myapplication.models;

import java.util.UUID;

public class Task {
    private String id;
    private String cityName;

    public Task(String cityName) {
        this.id = UUID.randomUUID().toString();
        this.cityName = cityName;
    }

    public String getId() {
        return id;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
}
