package com.dldev.service;

import com.dldev.entity.WeatherResponse;
import com.dldev.entity.WeatherResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {
    
    private static final double LDN_LAT = 51.5074;
    private static final double LDN_LON = -0.1278;  //
    
    private static final double MNK_LAT = 53.9045;
    private static final double MNK_LON = 27.5615;
    
    private final RestTemplate restTemplate;
    
    
    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    @Value("${weather.api.key}")
    private String apiKey;
    
    
    public List<WeatherResult> getWeatherForLondonAndMinsk() {
        List<WeatherResult> results = new ArrayList<>();
        
        // Лондон
        try {
            WeatherResponse ldnWeather = getWeatherByCoordinates(LDN_LAT, LDN_LON);
            results.add(new WeatherResult("London", LDN_LAT, LDN_LON, ldnWeather));
        } catch (Exception e) {
        }
        
        // Минск
        try {
            WeatherResponse minskWeather = getWeatherByCoordinates(MNK_LAT, MNK_LON);
            results.add(new WeatherResult("Минск", MNK_LAT, MNK_LON, minskWeather));
        } catch (Exception e) {
        }
        
        return results;
    }
    
    
    
    public WeatherResponse getWeatherByCoordinates(double lat, double lon) {
        // Формируем URL с параметрами
        String url = String.format(
                "https://api.api-ninjas.com/v1/weather?lat=%f&lon=%f",
                lat,
                lon
        );
        
        // Заголовки с API-ключом
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        
        // Выполняем запрос
        return restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                WeatherResponse.class
        ).getBody();
    }
}
