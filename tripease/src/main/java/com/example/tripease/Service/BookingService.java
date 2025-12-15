package com.example.tripease.Service;

import com.example.tripease.Converter.BookingConverter;
import com.example.tripease.DTOS.BookingInput;
import com.example.tripease.DTOS.BookingOutput;
import com.example.tripease.Exception.CabNotFoundException;
import com.example.tripease.Exception.customerNotFoundException;
import com.example.tripease.Repository.BookingRepository;
import com.example.tripease.Repository.CabRepository;
import com.example.tripease.Repository.DriverRepository;
import com.example.tripease.Repository.customerRepository;
import com.example.tripease.model.Booking;
import com.example.tripease.model.Cab;
import com.example.tripease.model.Driver;
import com.example.tripease.model.customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import static com.example.tripease.Enum.Tripstatus.Canceled;

import java.awt.print.Pageable;
import java.util.Optional;



@Service

public class BookingService {
    @Autowired
    customerRepository cs;
    @Autowired
    CabRepository cr;

    @Autowired
    DriverRepository dr;

    @Autowired
    BookingRepository br;


    public BookingOutput bookCab(BookingInput binfo, int cid) {

        Optional<customer> ans = cs.findById(cid);
        if (ans.isEmpty()) {
            throw new customerNotFoundException("invalid cinfo");
        }

        customer cc = ans.get();

        Cab availableCab = cr.findRandomAvailableCab();

        if (availableCab == null) {
            throw new CabNotFoundException("sorry! no cabs ");
        }

        Booking bb = BookingConverter.input(binfo, availableCab.getPer_km_rate());

        Booking booked = br.save(bb);

        cc.getBookings().add(bb);
        availableCab.setAvailable(false);


        Driver dd = dr.findDriverByCabId(availableCab.getCab_id());

        dd.getBookings().add(bb);

        customer cm = cs.save(cc);
        Driver dm = dr.save(dd);

//        sendEmail(cm);
        return BookingConverter.output(bb, cc, availableCab, dd);


    }





    public BookingOutput CancelCab(BookingInput binfo, int cid) {

        Booking bookingDetails = br.findDetails(cid);

         Optional<customer>cinfo = cs.findById(cid);
         customer cc = cinfo.get();


         int did = br.findDriver(cid);

        Optional<Driver> dinfo = dr.findById(did);
         Driver dd = dinfo.get();

         int cabId  = dr.findCab(did);

         Optional<Cab>cabInfo = cr.findById(cabId);
          Cab cab = cabInfo.get();

          cab.setAvailable(true);
          cc.getBookings().remove(bookingDetails);
          dd.getBookings().remove(bookingDetails);
          bookingDetails.setTripstatus(Canceled);

          br.deleteById(bookingDetails.getBooking_id());

          Cab cab1 = cr.save(cab);
          Driver d1 = dr.save(dd);
          customer c = cs.save(cc);

          return BookingConverter.output(bookingDetails,c,cab1,d1);

    }


//    private void sendEmail(customer cinfo) {
//
//        SimpleMailMessage sms = new SimpleMailMessage();
//
//        String text = " congrats!" + cinfo.getName() + "cab successfully booked";
//        sms.setFrom("dilipyadav93409@gmail.com");
//        sms.setTo(cinfo.getEmail());
//        sms.setSubject("Cab Booking");
//        sms.setText(text);
//        jms.send(sms);
//    }


}









