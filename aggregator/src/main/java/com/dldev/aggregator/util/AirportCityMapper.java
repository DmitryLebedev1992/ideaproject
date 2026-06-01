package com.dldev.aggregator.util;

import java.util.Map;

public class AirportCityMapper {
    
    // Маппинг: код аэропорта → название города в weather
    private static final Map<String, String> AIRPORT_TO_CITY = Map.of(
            "LDN", "London",
            "MNK", "Минск"
           
            // Добавьте другие по необходимости
    );
    
    public static String getCityNameByAirportCode(String airportCode) {
        return AIRPORT_TO_CITY.get(airportCode);
    }
}
