package com.example.tripease.Repository;

import com.example.tripease.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DriverRepository extends JpaRepository<Driver, Integer> {

    @Query(value = "SELECT * FROM driver WHERE cab_id = :cabId", nativeQuery = true)
    Driver findDriverByCabId(@Param("cabId") int cabId);
      @Query(value="SELECT cab_id FROM driver WHERE driver_id=:did ",nativeQuery = true)
    int findCab( @Param("did") int did);
}