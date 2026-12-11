package com.javarush.live;

import java.util.concurrent.CountDownLatch;

public class ThreadGroupPriorityLive {

    public static void main(String[] args) throws InterruptedException {

        ThreadGroup group = new ThreadGroup("workers");
        group.setMaxPriority(Thread.NORM_PRIORITY);

        CountDownLatch release = new CountDownLatch(1);

        Thread worker = new Thread(group, () -> {
            try {
                release.await();
            } catch (InterruptedException e) {
                System.out.println("Воркер получил прерывание");
                Thread.currentThread().interrupt();
            }
        }, "worker-1" );
        worker.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Группа: " + worker.getThreadGroup().getName());
        System.out.println("Запрошенный приоритет: " + Thread.MAX_PRIORITY);
        System.out.println("Приоритет потока: " + worker.getPriority());

        worker.start();
        group.interrupt();
        worker.join();
        System.out.println("Поток завершен: " + !worker.isAlive());

    }

}
