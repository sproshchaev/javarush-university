package com.javarush.live;

public class CounterRaceLive {

    private static final int INCREMENT = 1_000_000;

    private int count;

    private void increment() {
        count++;
    }

    private synchronized void incrementSync() {
        count++;
    }

    public static void main(String[] args) throws InterruptedException {
        CounterRaceLive plain = new CounterRaceLive();
        CounterRaceLive locked = new CounterRaceLive();

        System.out.println("Ожидаем: " + 2 * INCREMENT);
        runPair(plain::increment);
        System.out.println("Без синхронизации: " + plain.count);
        runPair(locked::incrementSync);
        System.out.println("С synchronized: " + locked.count);

    }

    private static void runPair(Runnable increment) throws InterruptedException {
        // Запуск нового потока:
        Runnable task = () -> {
            // 1) переопределение метода run()
            for (int i = 0; i < INCREMENT; i++) {
                increment.run();
            }
        };
        Thread first = new Thread(task); // 2) передать таску в поток
        Thread second = new Thread(task);

        first.start(); // 3) старт в отдельном потоке
        second.start();

        first.join(); // 4) подождать завершение
        second.join();
    }

}
