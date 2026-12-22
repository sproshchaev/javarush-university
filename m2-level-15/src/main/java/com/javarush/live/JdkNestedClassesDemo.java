package com.javarush.live;

import java.io.IOException;
import java.io.InputStream;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;

public class JdkNestedClassesDemo {

    private static class Topics extends AbstractList<String> {

        private final List<String> names = List.of("Внутренние классы", "Вложенные классы");

        @Override
        public String get(int index) {
            if (index > (names.size() - 1) || index < 0) {
                throw new IllegalArgumentException();
            }
            return names.get(index);
        }

        @Override
        public int size() {
            return names.size();
        }

    }

    public static void main(String[] args) {
        Iterator<String> topic = new Topics().iterator();
        System.out.println(topic.next());
        System.out.println(topic.next());

        Integer first = Integer.valueOf(100);
        Integer second = Integer.valueOf(100);

        System.out.println("Один объект Integer для 100? " + (first == second));

        try (InputStream empty = InputStream.nullInputStream()) {
            System.out.println("Результат read() = " + empty.read());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
