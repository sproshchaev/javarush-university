package com.javarush.live;

import java.util.concurrent.Semaphore;

public class SemaphorePermitDemo {

    private static final int PERMITS = 2;

    public static void main(String[] args) throws InterruptedException {
        Semaphore permits = new Semaphore(PERMITS);
        permits.acquire(PERMITS);
        try {
          tryUseConnection(permits);
        } finally {
            permits.release(PERMITS);
        }
        System.out.println("Свободных разрешений: " + permits.availablePermits());
    }

    private static void tryUseConnection(Semaphore permits) {
        if (!permits.tryAcquire()) {
            System.out.println("Свободных соединений нет");
            return;
        }
        try {
            System.out.println("Соединение получено!");
        } finally {
            permits.release();
        }
    }

}
