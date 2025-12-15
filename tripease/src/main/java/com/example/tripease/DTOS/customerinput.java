package com.example.tripease.DTOS;

import com.example.tripease.Enum.Gender;
import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class customerinput {

  private  String name ;
  private  int age ;
  private  String email;
  private  Gender gender;
}
