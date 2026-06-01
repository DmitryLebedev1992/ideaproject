package com.dldev.http.dto;

import lombok.*;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class SeatDTO {
    private Integer aircraftId;
    private String seatNo;
}
