package com.dldev.http.dto;

import com.dldev.http.entity.FlightStatus;
import lombok.*;


import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class FlightFullDTO {
    private Long id;
    private String flightNo;
    private String departureDate;
    private String departureAirportCode;
    private String arrivalDate;
    private String arrivalAirportCode;
    private Integer aircraftId;
    private FlightStatus status;
}
