package com.javarush.live;

public class ThreadPrinterDemo {

    public static void main(String[] args) throws InterruptedException {
        Printer vasya = new Printer("Вася");
        Printer kolya = new Printer("Коля");

        vasya.start(); // первый поток
        kolya.start(); // второй поток

        vasya.join();
        kolya.join();
        System.out.println("Обе нити завершились!"); // окончание потока мэйн

    }

    private static class Printer extends Thread {
        Printer(String name) {
            super(name);
        }

        @Override
        public void run() {
            System.out.println("Я " + getName());
        }
    }

}
