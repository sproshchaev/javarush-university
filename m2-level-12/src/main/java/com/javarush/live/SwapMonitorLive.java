package com.javarush.live;

public class SwapMonitorLive {

    public static void main(String[] args) throws InterruptedException {
        MyClass people = new MyClass();
        Thread block = new Thread(people::swap, "block");
        Thread method = new Thread(people::swapMethod, "method");

        block.start();
        method.start();

        block.join();
        method.join();

        System.out.println("Итог: " + people.name1 + ", " + people.name2);
    }

    private static class MyClass {
        private String name1 = "Оля";
        private String name2 = "Лена";

        void swap() {
            synchronized (this) {
                swapNames();
            }
        }

        synchronized void swapMethod() {
            swapNames();
        }

        private void swapNames() {
            String s = name1;
            name1 = name2;
            name2 = s;
            System.out.printf("%s: %s, %s%n", Thread.currentThread().getName(),
                    name1, name2);
        }

    }

}
