package com.javarush.example;

import java.util.StringJoiner;
import java.util.concurrent.*;

public class SingleAndFixedPoolDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException, TimeoutException {
        showSingleWorker();
        showFixedPoolQueue();
    }

    private static void showSingleWorker() throws ExecutionException, InterruptedException, TimeoutException {

        ExecutorService pool = Executors.newSingleThreadExecutor(
                task -> new Thread(task, "single-worker")
        );

        try {
            StringJoiner order = new StringJoiner(" -> ");
            pool.submit(() -> order.add("A"));
            pool.submit(() -> order.add("B"));
            Future<String> result = pool.submit(() -> {
                order.add("С");
                return order + " (" + Thread.currentThread().getName() + ")";
            });
            System.out.println("Порядок выполнения: " + result.get(5, TimeUnit.SECONDS));
        } finally {
            pool.shutdownNow();
        }

    }

    private static void showFixedPoolQueue() throws InterruptedException, ExecutionException, TimeoutException {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        CountDownLatch workerStarted = new CountDownLatch(2);
        CountDownLatch releaseWorkers = new CountDownLatch(2);

        Callable<String> holdWorker = () -> {
            workerStarted.countDown();
            releaseWorkers.await();
            return Thread.currentThread().getName();
        };

        try {
            Future<String> first = pool.submit(holdWorker);
            Future<String> second = pool.submit(holdWorker);
            if (!workerStarted.await(5, TimeUnit.SECONDS)) {
                throw new IllegalStateException("Оба потока должны начать работу");

            }

            Future<String> third = pool.submit(() -> Thread.currentThread().getName());
            System.out.println("Третья задача ждет: " + !third.isDone());

            releaseWorkers.countDown();
            String firstWorker = first.get(5, TimeUnit.SECONDS);
            String secondWorker = second.get(5, TimeUnit.SECONDS);
            String thirdWorker = third.get(5, TimeUnit.SECONDS);

            boolean reused = thirdWorker.equals(firstWorker) || thirdWorker.equals(secondWorker);
            System.out.println("Трьетью задачу выполнил один из двух потоков: " + reused);
        } finally {
            releaseWorkers.countDown();
            pool.shutdownNow();
        }

    }

}
