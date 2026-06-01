package com.dldev.http.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
private Long id;
private String passengerNo;
private String passengerName;
private Long flightId;
private String seatNo;
private BigDecimal cost;
}
