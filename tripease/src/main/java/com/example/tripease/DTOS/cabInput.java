package com.example.tripease.DTOS;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class cabInput {

     String cabno;
     String cabtype;
     double per_km_rate;
}
