package com.javarush.live;

import java.util.List;

public class Cat {
    private String name;
    public int age;
    private final List<String> tags = List.of("домашний");

    public Cat(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String describe(String prefix) {
        return prefix + " " + name + ", возраст " + age;
    }

}
