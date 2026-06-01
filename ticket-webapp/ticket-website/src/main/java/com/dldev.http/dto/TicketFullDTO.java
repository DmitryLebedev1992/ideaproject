package com.dldev.http.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class TicketFullDTO {
    Long id;
    String passenger_no;
    String passenger_name;
    Long flight_id;
    String seat_no;
    BigDecimal cost;
}
