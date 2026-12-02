package com.orgexample.springdatajpa.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
public class CreateUserDto {
    private String  name;
    private String  email;
}
