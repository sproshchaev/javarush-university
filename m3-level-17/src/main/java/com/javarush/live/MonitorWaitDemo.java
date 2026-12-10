package com.javarush.live;

import java.util.ArrayDeque;
import java.util.Queue;

public class MonitorWaitDemo {

    static class Inbox {
        private final Queue<String> messages = new ArrayDeque<>();

        synchronized void put(String message) {
            messages.add(message);
            System.out.println("Производитель положил: " + message);
            notifyAll();
        }

        synchronized String take() throws InterruptedException {
            System.out.println("Потребитель проверят очередь");
            while (messages.isEmpty()) {
                wait();
            }
            return messages.remove();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Inbox inbox = new Inbox();
        Thread producer = new Thread(() -> inbox.put("Сообщение-А1"));

        synchronized (inbox) {
            producer.start();
            String message = inbox.take();
            System.out.println("Потребитель получил: " + message);
        }

    }

}
