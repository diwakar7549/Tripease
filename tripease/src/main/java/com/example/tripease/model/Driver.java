package com.example.tripease.model;

import com.example.tripease.Enum.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Builder


public class Driver {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int driver_id;
    private String name ;
    private int age;
    @Column(unique = true,nullable = false)
    private String email;
    @Enumerated(value=EnumType.STRING)
    private Gender gender;

//    drivertobookingmapping

    @OneToMany(cascade = CascadeType.ALL)
            @JoinColumn(name = "driver_id")
    List<Booking> bookings = new ArrayList<>();


//    drivertocabmapping

    @OneToOne(cascade=CascadeType.ALL)
            @JoinColumn(name= "cab_id")
    Cab cab;
}
