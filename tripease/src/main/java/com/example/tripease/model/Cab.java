package com.example.tripease.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Cab {
         @Id
                 @GeneratedValue(strategy= GenerationType.IDENTITY)
    int cab_id;

    String cabno;

    double per_km_rate;

    boolean available;

    String cabtype;


}
