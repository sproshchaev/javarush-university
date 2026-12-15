package com.javarush.live2.funint;

import java.util.function.IntBinaryOperator;
import java.util.function.IntSupplier;
import java.util.function.IntUnaryOperator;

public class LambdaBasicsDemo {

    // Функциональный интерфейс  = 1 абстрактный метод
    @FunctionalInterface
    interface IntOperation {
        // 1 абстрактный метод
        int apply(int value);

        private void get() {
            System.out.println("Это обычный метод");
        }

    }

    public static void main(String[] args) {

        // Та же операция через анонимный класс
        IntOperation doubleWithAnonymousClass = new IntOperation() {
            @Override
            public int apply(int value) {
                return value * 2;
            }
        };
        System.out.println("Анонимный класс: " + doubleWithAnonymousClass.apply(5));

        // Та же операция (короче): один параметр и одно выражение
        IntOperation doubleWithLambda = value -> value * 2;
        System.out.println("Лямбда: " + doubleWithLambda.apply(5));

        // Один параметр
        IntUnaryOperator oneParameter = number -> number * 2;
        System.out.println("Один параметр без скобок: " + oneParameter.applyAsInt(5));

        // Два параметра
        IntBinaryOperator twoParameters = (first, second) -> first + second;
        System.out.println("Два параметра: " + twoParameters.applyAsInt(3, 4));

        // Без параметров
        IntSupplier noParameters = () -> 42;
        System.out.println("Без параметров: " + noParameters.getAsInt());

        // Несколько инструкций
        IntUnaryOperator blockBody = number -> {
            System.out.println("Получили число: " + number);
            return number * 2;
        };
        System.out.println("Результат блока: " + blockBody.applyAsInt(5));

    }

}
