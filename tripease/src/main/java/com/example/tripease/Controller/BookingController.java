package com.example.tripease.Controller;

import com.example.tripease.DTOS.BookingInput;
import com.example.tripease.DTOS.BookingOutput;
import com.example.tripease.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")

public class BookingController {


    @Autowired
    BookingService bs;

    @PostMapping("/cabBooking")

    public BookingOutput bookCab(@RequestBody  BookingInput binfo ,@RequestParam("cid") int cid){
        return bs.bookCab(binfo,cid);
    }

    @DeleteMapping("/cancelBooking")
    public BookingOutput CancelCab(@RequestBody BookingInput binfo,@RequestParam("cid")int cid){

        return  bs.CancelCab(binfo,cid);

    }




}
