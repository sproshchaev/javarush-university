package com.javarush.live2.stream;

import java.util.ArrayList;
import java.util.List;

public class LoopVsStreamDemo {

    public static void main(String[] args) {
        // Откуда получаем (источник): Arrays.stream(..), Stream.of(..)
        // У стрима есть 3 части:
        //   - (1) источник (создание)
        //   - (2) промежуточные операции (отбор, преобразование - может быть несколько)
        //         - filter
        //         - map
        //         - sorted
        //         - distinct
        //         - limit
        //   - (3) терминальная операция (приземляем итог)
        //         - toList
        //         - count
        //         - forEach

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // 1) Императивный подход
        List<Integer> resultWithLoop = new ArrayList<>();

        for (Integer number : numbers) {
            if (number % 2 == 0) {
                resultWithLoop.add(number * 2);
            }
        }

        // 2) Stream: источник -> фильтр/преобр -> список
        List<Integer> resultWithStream = numbers.stream()   // источник (1)
                .filter(number -> (number % 2 == 0)) // фильтрация (2.1)
                .map(number -> number * 2)           // преобразование (2.2)
                .toList();                                  // преобразование в лист (3)

        System.out.println("Исходные числа: " + numbers);
        System.out.println("Через цикл: " + resultWithLoop);
        System.out.println("Через Stream: " + resultWithStream);

    }

}
