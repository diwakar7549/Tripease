package com.example.tripease.Service;

import com.example.tripease.Converter.driverConverter;
import com.example.tripease.DTOS.driverinput;
import com.example.tripease.DTOS.driveroutput;
import com.example.tripease.Repository.DriverRepository;
import com.example.tripease.model.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DriverService {

    @Autowired
    DriverRepository drive;

    public driveroutput postDriver(driverinput dinfo) {

         Driver dd = driverConverter.input(dinfo);
         Driver dans =   drive.save(dd);

         return driverConverter.output(dans);



    }
}
