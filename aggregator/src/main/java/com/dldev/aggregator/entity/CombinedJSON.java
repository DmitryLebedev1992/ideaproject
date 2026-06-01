package com.dldev.aggregator.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CombinedJSON {
    
    private String cityName;
    private Double windSpeed;
    private Integer minTemp;
    private Integer maxTemp;
    
    // === Из Flight ===
    private String flightNo;
    private String departureDate;
    private String arrivalDate;
    private List<String> availableSeats;
    
    // === Из Employee ===
    private Integer employeeId;
    private String employeeName;
    private String employeeSurname;
    private String department;
    private Integer salary;
}
