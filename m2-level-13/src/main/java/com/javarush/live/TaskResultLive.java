package com.javarush.live;

import java.io.IOException;
import java.util.concurrent.*;

public class TaskResultLive {

    public static void main(String[] args) throws ExecutionException, InterruptedException, TimeoutException {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        executor.execute(
                () -> System.out.println("execute: задача выполнена"));

        Future<?> action = executor.submit(() -> System.out.println("execute: действие выполнено"));
        System.out.println("Результат Runnable: " + action.get());

        Callable<Integer> calculation = () -> 6 * 7;
        Future<Integer> result = executor.submit(calculation);

        System.out.println("Результат Callable: " + result.get());

        Callable<Integer> failing = () -> {
            throw new IOException("файл недоступен");
        };

        executor.submit(failing).get();
        showTimeoutAndCancel(executor);

        executor.shutdown();

    }

    private static void showTimeoutAndCancel(ExecutorService executor) throws InterruptedException, ExecutionException, TimeoutException {
        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        Future<String> waiting = executor.submit(() -> {
            started.countDown();
            release.await();
            return "готово";
        });

        if (started.await(5, TimeUnit.SECONDS)) {
            throw new IllegalArgumentException("Рабочая задача не стартовала");
        }
        waiting.get(100, TimeUnit.MILLISECONDS);
    }

}
