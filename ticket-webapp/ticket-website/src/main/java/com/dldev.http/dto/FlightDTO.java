package com.dldev.http.dto;

import lombok.*;

@Getter
@AllArgsConstructor
@EqualsAndHashCode
@ToString
@Builder
public class FlightDTO {
    Long id;
    String description;
}
