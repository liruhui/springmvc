package com.shangma.cn.entity;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class Animal {
    private Person person;
    private List<Person> list;
    private Map<String,String> map;
}
