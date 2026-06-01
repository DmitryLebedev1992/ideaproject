package com.dldev.entity;

import lombok.Data;

@Data
public class WeatherResponse {
    private double temp;
    private double feels_like;
    private int humidity;
    private double wind_speed;
    private int wind_degrees;
    private int min_temp;
    private int max_temp;
    private int cloud_pct;
    private long sunrise;
    private long sunset;
}
