package com.javarush.live;

public class VolatilePublicationLive {

    private static String message;
    private static volatile boolean ready;

    public static void main(String[] args) throws InterruptedException {
        Thread reader = new Thread(() -> {
            while (!ready) {
                Thread.onSpinWait();
            }
            System.out.println(message);
        });

        reader.start();
        message = "Данные готовы";
        ready = true;
        reader.join();
    }

}
