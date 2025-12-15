package com.example.tripease.Controller;

import com.example.tripease.DTOS.driverinput;
import com.example.tripease.DTOS.driveroutput;
import com.example.tripease.Service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Driver")
public class DriverController {

       @Autowired
       DriverService ds;
     @PostMapping("/postDriver")
    public driveroutput postDriver( @RequestBody driverinput dinfo){
          return ds.postDriver(dinfo);
     }

}
