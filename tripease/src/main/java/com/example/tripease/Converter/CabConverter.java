package com.example.tripease.Converter;

import com.example.tripease.DTOS.cabInput;
import com.example.tripease.DTOS.cabOutput;
import com.example.tripease.model.Cab;
import com.example.tripease.model.Driver;

public class CabConverter {

    public static Cab input (cabInput cinfo){

        return Cab
                .builder()
                .cabno(cinfo.getCabno())
                .cabtype(cinfo.getCabtype())
                .per_km_rate(cinfo.getPer_km_rate())
                .available(true)
                .build();
    }


    public static cabOutput output(Cab cab , Driver driver){


      return   cabOutput
                .builder()
                .cabno(cab.getCabno())
        .cabtype(cab.getCabtype())
                .per_km_rate(cab.getPer_km_rate())
                .available(cab.isAvailable())
                .driver(driverConverter.output(driver))
                .build();


    }

}
