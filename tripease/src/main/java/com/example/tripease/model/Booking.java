package com.example.tripease.model;

import com.example.tripease.Enum.Tripstatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
 @NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder

public class Booking {
     @Id
             @GeneratedValue(strategy= GenerationType.IDENTITY)
    int booking_id;

    String src;

    String dest;

    double billamount;

    double totaldistance;

    Tripstatus tripstatus;

    @CreationTimestamp
    Date bookingDate;
}
