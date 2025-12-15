package com.example.tripease.Converter;
import com.example.tripease.DTOS.customerOutput;
import com.example.tripease.DTOS.customerinput;
import com.example.tripease.model.customer;

public class convert {


    public static customer input(customerinput cinfo){
//

         customer cans = customer.builder()
                 .name(cinfo.getName())
                 .age(cinfo.getAge())
                 .email(cinfo.getEmail())
                 .gender(cinfo.getGender())
                 .build();

         return cans ;

    }

    public static customerOutput output(customer cinfo){

        customerOutput nans = customerOutput.builder()
                .name(cinfo.getName())
                .age(cinfo.getAge())
                .email(cinfo.getEmail())
                .build();



        return nans ;

    }



}
