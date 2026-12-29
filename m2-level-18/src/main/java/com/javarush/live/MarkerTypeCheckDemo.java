package com.javarush.live;

import java.io.Serializable;

public class MarkerTypeCheckDemo {

    static class Order implements Serializable {
    }

    static void accept(Serializable payload) {
        System.out.println("Принят объект " + payload.getClass().getSimpleName());
    }

    public static void main(String[] args) {
        accept(new Order());
        // accept(new Object()); // java: incompatible types: java.lang.Object cannot be converted to java.io.Serializable
    }

}
