package com.javarush.live2.funint;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfacesDemo {

    public static void main(String[] args) {

        // Проверка: Predicate<T> проверяет условие и возвращает boolean: test(T value)
        Predicate<Integer> isEven = number -> (number % 2 == 0);
        System.out.println("Четное? " + isEven.test(4));

        // Преобразование: Function<T, R> принимает два значения типа T возвращает R: apply(T value)
        Function<Integer, Integer> multiplyByTen = n -> n * 10;
        System.out.println("Умножить на 10: " + multiplyByTen.apply(4));

        // Действие: Consumer<T> выполяет действие и не возвр результ: accept(T value)
        Consumer<Integer> printNumber = number -> System.out.println("Число: " + number);
        printNumber.accept(100);

        // Получение: Supplier<T> не принимает аргументы и возвращает T: get()
        Supplier<Integer> getNum = () -> 1000;
        System.out.println("Целое число: " + getNum.get());

        Supplier<String> getStr = () -> "Привет, Java!";
        String greeting = getStr.get();
        System.out.println(greeting);

        // Сравнение: Comparator - сравнение двух объектов: int compare(T o1, T o2);
                                                                 // (x < y) ? -1 : ((x == y) ? 0 : 1);
        Comparator<String> byLen = (first, second) -> Integer.compare(first.length(), second.length());
        System.out.println("Go и Java: " + byLen.compare("Go", "Java")); // Go и Java: -1

    }




}
