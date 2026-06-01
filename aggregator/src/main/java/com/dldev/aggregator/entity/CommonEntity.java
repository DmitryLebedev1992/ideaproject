package com.dldev.aggregator.entity;

import java.util.List;

// это полная сущность, я ее не использую, так как большой объем данных
// нужно выводить CombinedJSON!!!!!
public class CommonEntity {
    
    //это из билетов
    private Long id;
    private String flightNo;
    private String departureDate;
    private String departureAirportCode;
    private String arrivalDate;
    private String arrivalAirportCode;
    private Integer aircraftId;
    private String status;
    private List<String> availableSeats;
    
    //это из employee
    
    private String name;
    private String surname;
    private String department;
    private int salary;
    
    //это из погоды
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





//
//    private String cityName;   // "Москва"
//    private String timeZone;    // "Europe/Moscow"
//    private String currentTime;  // "16:57:26"
//    private String currentDate;  // "21.03.2026"
//    private String dayOfWeek;

