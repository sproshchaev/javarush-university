package com.javarush.live2.funint;

import java.util.ArrayList;
import java.util.List;

public class LoopVsStreamDemo {

    public static void main(String[] args) {

        // Императивный стиль
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        List<Integer> result = new ArrayList<>();

        for (Integer number : numbers) {
            if (number % 2 == 0) {
                result.add(number * 2);
            }
        }
        System.out.println("Исходные числа: " + numbers);
        System.out.println("Результат: " + result);

        // Функциональный стиль: оставь только четные и затем каждое умн на 2
        // 1. Функция как преобразование значения
        // 2. Чистая функция
        // 3. Меньше неожиданностей
        // Инструменты ФП: лямбды, ФИ, ссылки на методы (::), Stream API.

        // 1. Функциональный интерфейс

    }

}
