package com.example.tripease.Repository;

import com.example.tripease.model.Cab;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;

public interface CabRepository extends JpaRepository<Cab, Integer> {

    @Query(value = "SELECT * FROM Cab WHERE available = true ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Cab findRandomAvailableCab();
}