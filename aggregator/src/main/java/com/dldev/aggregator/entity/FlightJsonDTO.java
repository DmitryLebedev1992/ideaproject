package com.dldev.aggregator.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightJsonDTO {
    private Long id;
    private String flightNo;
    
    private String departureDate;
    
    private String departureAirportCode;
    
    private String arrivalDate;
    
    private String arrivalAirportCode;
    
    private Integer aircraftId;
    
    private String status;
    
    private List<String> availableSeats;
}
