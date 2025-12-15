package com.example.tripease.Converter;

import com.example.tripease.DTOS.driverinput;
import com.example.tripease.DTOS.driveroutput;
import com.example.tripease.model.Driver;


public class driverConverter {

    public static Driver input(driverinput dinfo){

     return    Driver.builder()
                .name(dinfo.getName())
                .age(dinfo.getAge())
                .email(dinfo.getEmail())
             .gender(dinfo.getGender())
                .build();


    }

    public static driveroutput output(Driver dinfo){

        return     driveroutput
                    .builder()
                    .name(dinfo.getName())
                    .age(dinfo.getAge())
                    .email(dinfo.getEmail())
                    .build();
         }

}
