package com.example.tripease.Converter;

import com.example.tripease.DTOS.BookingInput;
import com.example.tripease.DTOS.BookingOutput;
import com.example.tripease.Enum.Tripstatus;
import com.example.tripease.model.Booking;
import com.example.tripease.model.Cab;
import com.example.tripease.model.Driver;
import com.example.tripease.model.customer;

import static com.example.tripease.Enum.Tripstatus.Ongoing;

public class BookingConverter {


    public static Booking input (BookingInput binfo,double rate){

        return Booking
                .builder()
                .src(binfo.getSrc())
                .dest(binfo.getDst())
                .tripstatus(Ongoing)
                .totaldistance(binfo.getTotaldistance())
                .billamount(binfo.getTotaldistance()*rate)
                .build();
    }


    public static BookingOutput output (Booking booked , customer cc , Cab cab, Driver driver){

             return BookingOutput
                     .builder()
                     .src(booked.getSrc())
                     .dest(booked.getDest())
                     .billamount(booked.getBillamount())
                     .tripstatus(booked.getTripstatus())
                     .totaldistance(booked.getTotaldistance())
                     .bookingDate(booked.getBookingDate())
                     .cinfo(convert.output(cc))
                     .driverInfo(CabConverter.output(cab,driver))

                     .build();

    }

}
