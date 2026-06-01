package com.dldev.http.dto;

import lombok.*;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class TicketDTO {
    Long id;
    Long flightId;
    String seatNo;
}
