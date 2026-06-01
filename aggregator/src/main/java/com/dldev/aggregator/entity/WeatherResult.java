package com.dldev.aggregator.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherResult {
    
    private String cityName;      // "Москва"
    private double latitude;      // 55.7558
    private double longitude;     // 37.6173
    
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
