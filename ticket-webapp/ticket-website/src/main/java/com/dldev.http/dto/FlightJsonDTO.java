package com.dldev.http.dto;

import com.dldev.http.entity.FlightStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightJsonDTO {
    
    private Long id;
    
    private String flightNo;
    
//    @JsonFormat(pattern = "yyyy-MM-dd")
    private String departureDate;
    
    private String departureAirportCode;
    
//    @JsonFormat(pattern = "yyyy-MM-dd")
    private String arrivalDate;
    
    private String arrivalAirportCode;
    
    private Integer aircraftId;
    
    private FlightStatus status;
    
    private List<String> availableSeats;
}
