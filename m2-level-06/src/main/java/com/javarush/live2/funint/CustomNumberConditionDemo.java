package com.javarush.live2.funint;

import java.util.List;

public class CustomNumberConditionDemo {

    @FunctionalInterface
    interface NumberCondition {
        boolean test(int number);
    }

    private static void printNumber(String title,
                                    List<Integer> numbers,
                                    NumberCondition condition) {
        System.out.println(title);

        for (Integer number : numbers) {
            if (condition.test(number)) {
                System.out.print(number + ", ");
            }
        }

        System.out.println();

    }

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // Вывести только четные числа
        printNumber("Четные числа: ", numbers, number -> number % 2 == 0);

        // Вывести числа больше трех
        printNumber("Числа > 3", numbers, number -> number > 3);

    }


}
