package com.example.tripease.Repository;

import com.example.tripease.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Integer> {

     @Query(value="SELECT * FROM booking WHERE customer_id = :cid ",nativeQuery = true)
    Booking findDetails(@Param("cid") int cid);

    @Query(value="Select driver_id FROM booking WHERE customer_id=:cid",nativeQuery = true
    )
    int findDriver(@Param("cid") int cid);
}
