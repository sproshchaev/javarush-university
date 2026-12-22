package com.javarush.live;

public class AnonymousThreadDemo {

    public static void main(String[] args) throws InterruptedException {

        Thread worker = new Thread("lesson-worker") {
            @Override
            public void run() {
                System.out.println("Работа в потоке " + Thread.currentThread().getName());
            }
        };

        System.out.println("Объект потока создан");
        worker.start();
        worker.join();
        System.out.println("Поток завершился");
    }

}
