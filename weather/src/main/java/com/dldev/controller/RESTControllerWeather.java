package com.dldev.controller;

import com.dldev.entity.WeatherResponse;
import com.dldev.entity.WeatherResult;
import com.dldev.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class RESTControllerWeather {
    
    private final WeatherService weatherService;
    
    
    public RESTControllerWeather(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    
    @GetMapping("/cities")
    public List<WeatherResult> getCitiesWeather() {
        return weatherService.getWeatherForLondonAndMinsk();
    }
    
    /**
     * GET /api/weather?lat=55.75&lon=37.62
     * Возвращает погоду по конкретным координатам
     */
    @GetMapping
    public WeatherResponse getWeatherByCoordinates(
            @RequestParam double lat,
            @RequestParam double lon) {
        return weatherService.getWeatherByCoordinates(lat, lon);
    }
}
