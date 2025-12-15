package com.example.tripease.Service;

import com.example.tripease.Converter.convert;
import com.example.tripease.DTOS.customerOutput;
import com.example.tripease.DTOS.customerinput;
import com.example.tripease.Enum.Gender;
import com.example.tripease.Exception.customerNotFoundException;
import com.example.tripease.Repository.customerRepository;
import com.example.tripease.model.customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service

public class customerService {


    @Autowired
    customerRepository cus;

    public customer addCustomer(customer custom){

        return  cus.save(custom);
    }

    public customer getCustomer(int cid) {

        Optional<customer> optionalans = cus.findById(cid);

        if (optionalans.isEmpty()){
              throw new customerNotFoundException("invalid cid");
        }
         return optionalans.get();
    }

    public customerOutput postCustomerInfo(customerinput cinfo) {

//        customer ncustomer = new customer ();
//            ncustomer.setName( customerinput.getName());
//            ncustomer.setAge(customerinput.getAge());
//            ncustomer.setEmail(customerinput.getEmail());
//            ncustomer.setGender(customerinput.getGender());

            customer ncustomer = convert.input(cinfo);
            customer ans = cus.save(ncustomer);
            return  convert.output(ans);

//            customerOutput nans = new customerOutput();
//
//            nans.setName(ans.getName());
//            nans.setAge(ans.getAge());
//            nans.getEmail(ans.getEmail());





    }


    public customerOutput getCustomerInfo(int cid) {

         Optional<customer> ans = cus.findById(cid);

          if (ans.isEmpty()){
              throw new customerNotFoundException("invalid cid");
          }
//
//        customerOutput nans = new customerOutput();
//
//        nans.setName(ans.getName());
//        nans.setAge(ans.getAge());
//        nans.getEmail(ans.getEmail());
//
//        return nans ;
        customer cans = ans.get();

        return convert.output(cans);

    }

    public List<customerOutput> getByGenderAndAge(Gender gender, int age) {

        List<customer>ans = cus.findByGenderAndAge(gender,age);

           if (ans.size()==0){
               throw new customerNotFoundException("invalid input");
           }

           List<customerOutput>myans = new ArrayList<>();

           for(customer c:ans){
               customerOutput mans = convert.output(c);
               myans.add(mans);
           }
           return myans;

    }


    public List<customerOutput> getGreaterThan(Gender gender, int age) {

        List<customer>ans = cus.getGreaterThan(gender,age);
        if (ans.size()==0){
            throw new customerNotFoundException("invalid input");
        }

        List<customerOutput>myans = new ArrayList<>();

        for(customer c:ans){
            customerOutput mans = convert.output(c);
            myans.add(mans);
        }
        return myans;


    }
}
