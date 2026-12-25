package com.javarush.live;

import java.lang.reflect.Field;

public class FieldUpdateDemo {

    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException {
        Cat cat = new Cat("Tom", 3);
        Class<? extends Cat> catClass = cat.getClass();
        System.out.println("До");

        Field age = catClass.getField("age");
        age.setInt(cat, 4);

        try {
            catClass.getField("name");
        } catch (NoSuchFieldException e) {
            System.out.println("getField(\"name\") - " + e.getClass().getSimpleName());
        }

        Field name = catClass.getDeclaredField("name");
        System.out.println("Доступ к name до записи " + name.canAccess(cat));

        name.setAccessible(true);

        System.out.println("Доступ к name во время записи " + name.canAccess(cat));
        name.set(cat, "Jerry");

        name.setAccessible(false);

        System.out.println("Доступ к name после записи " + name.canAccess(cat));
        System.out.println(cat.describe("После"));

    }

}
