package com.example.tripease.DTOS;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class cabOutput {
    String cabno;
    String cabtype;
    boolean available;
    driveroutput driver ;
    double per_km_rate;
}
