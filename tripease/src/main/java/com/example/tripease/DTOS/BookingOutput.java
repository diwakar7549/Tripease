package com.example.tripease.DTOS;

import com.example.tripease.Enum.Tripstatus;
import com.example.tripease.model.customer;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookingOutput {

    String src;

    String dest;

    double billamount;

    double totaldistance;

    Tripstatus tripstatus;


    Date bookingDate;

     customerOutput  cinfo;

     cabOutput driverInfo;


}
