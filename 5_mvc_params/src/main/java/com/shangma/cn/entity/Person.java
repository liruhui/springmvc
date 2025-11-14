package com.shangma.cn.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {

    private String username;
    private int age;
    private String married;
    private String address;
    private String email;
}
