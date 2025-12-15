package com.example.tripease.Service;

import com.example.tripease.Converter.CabConverter;
import com.example.tripease.Converter.driverConverter;
import com.example.tripease.DTOS.cabInput;
import com.example.tripease.DTOS.cabOutput;
import com.example.tripease.Exception.driverNotFoundException;
import com.example.tripease.Repository.CabRepository;
import com.example.tripease.Repository.DriverRepository;
import com.example.tripease.model.Cab;
import com.example.tripease.model.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CabService {

    @Autowired
    DriverRepository ds;

    public cabOutput postCabDetails(cabInput cinfo, int driverId) {

        Optional<Driver> driverInfo  = ds.findById(driverId);

        if (driverInfo.isEmpty()){
            throw new driverNotFoundException("invalid driverId");
        }
         Driver dd = driverInfo.get();
        Cab cc = CabConverter.input(cinfo);

          dd.setCab(cc);
       Driver savedDriver =    ds.save(dd);

       return  CabConverter.output(savedDriver.getCab(),  savedDriver);


    }
}
