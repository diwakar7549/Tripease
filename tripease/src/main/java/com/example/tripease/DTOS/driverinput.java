package com.example.tripease.DTOS;

import com.example.tripease.Enum.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class driverinput {

    String name ;
    int age ;
    String email;
    Gender gender;
}
