package com.javarush.live;

public class RunnablePrinterDemo {

    public static void main(String[] args) {
        Printer printer = new Printer();
                                                  //  the name of the new thread
        Thread childThread = new Thread(printer, "printer");
        childThread.run();
        childThread.start();

    }


    private static class Printer implements Runnable {
        @Override
        public void run() {
            System.out.println("Я принтер " + Thread.currentThread().getName() + "!");
        }
    }

}

