package com.javarush.live;

public class SleepDemo {

    public static void main(String[] args) throws InterruptedException {
        String threadName = Thread.currentThread().getName();

        System.out.println(threadName + " перед паузой");
        Thread.sleep(2000);
        System.out.println(threadName + " после паузы");

    }

}
