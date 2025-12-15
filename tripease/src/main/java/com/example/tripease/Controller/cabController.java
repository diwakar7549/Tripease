package com.example.tripease.Controller;

import com.example.tripease.DTOS.cabInput;
import com.example.tripease.DTOS.cabOutput;
import com.example.tripease.Service.CabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cab")
public class cabController {


    @Autowired
    CabService cabs;
    @PostMapping("/register")

    public cabOutput postCabDetails(@RequestBody cabInput cinfo, @RequestParam("driverid")int driverId){

        return cabs. postCabDetails(cinfo,driverId);

    }

}
