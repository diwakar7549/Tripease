package com.example.tripease.Controller;

import com.example.tripease.DTOS.customerOutput;
import com.example.tripease.DTOS.customerinput;
import com.example.tripease.Enum.Gender;
import com.example.tripease.Service.customerService;
import com.example.tripease.model.customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class customerController {

    @Autowired
    customerService  customerservice;
     @PostMapping("/add")
    public ResponseEntity addCustomer(@RequestBody customer custom){

         customer ans = customerservice.addCustomer(custom);
         return new ResponseEntity(ans, HttpStatus.CREATED);



    }
     @GetMapping("/getcustomer")
    public ResponseEntity getCustomer( @RequestParam("cinfo") int cid){


           customer ans = customerservice.getCustomer(cid);
         return new ResponseEntity(ans,HttpStatus.CREATED);



    }


    @PostMapping("/postcustomerdetails")
    public customerOutput postCustomerInfo(@RequestBody customerinput cinfo){

         return customerservice.postCustomerInfo(cinfo);
    }


    @GetMapping("/getcustomerinfo")
    public customerOutput getCustomerInfo(@RequestParam("cinfo") int cid){

           return customerservice.getCustomerInfo(cid);
    }

    @GetMapping("/getbygenderandage")
    public List<customerOutput > getByGenderAndAge(@RequestParam("gender") Gender gender, @RequestParam("age")int age){

         return customerservice.getByGenderAndAge(gender,age);
    }


//     gettingrecordgreaterthanage
      @GetMapping("/get")
    public List<customerOutput>getGreaterThan(@RequestParam("gender")Gender gender,@RequestParam("age")int age){

           return customerservice.getGreaterThan(gender,age);


    }



}
