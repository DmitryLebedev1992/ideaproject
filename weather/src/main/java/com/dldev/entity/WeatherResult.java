package com.dldev.entity;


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
    
    // Дополнительный конструктор
    public WeatherResult(String cityName, double latitude, double longitude, WeatherResponse response) {
        this.cityName = cityName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.temp = response.getTemp();
        this.feels_like = response.getFeels_like();
        this.humidity = response.getHumidity();
        this.wind_speed = response.getWind_speed();
        this.wind_degrees = response.getWind_degrees();
        this.min_temp = response.getMin_temp();
        this.max_temp = response.getMax_temp();
        this.cloud_pct = response.getCloud_pct();
        this.sunrise = response.getSunrise();
        this.sunset = response.getSunset();
    }
    
}
