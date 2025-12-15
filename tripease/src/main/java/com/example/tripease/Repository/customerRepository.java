package com.example.tripease.Repository;

import com.example.tripease.Enum.Gender;
import com.example.tripease.model.customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface customerRepository extends JpaRepository<customer,Integer> {

    List<customer> findByGenderAndAge(Gender gender, int age);

    @Query("select c from customer c where  c. gender = :gender and age>:age")
    List<customer> getGreaterThan(@Param("gender") Gender gender,@Param("age") int age);
}
