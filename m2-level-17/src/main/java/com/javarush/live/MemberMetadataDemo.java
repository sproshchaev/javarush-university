package com.javarush.live;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class MemberMetadataDemo {

    public static void main(String[] args) throws NoSuchFieldException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Cat cat = new Cat("Tom", 3);
        Class<? extends Cat> catClass = cat.getClass();

        Field tags = catClass.getDeclaredField("tags");

        // private final List<String> tags = List.of("домашний");
        System.out.println("Поле " + tags.getName());
        System.out.println("Модификаторы " + Modifier.toString(tags.getModifiers()));
        System.out.println("getType() " + tags.getType().getTypeName());
        System.out.println("getGenericType() " + tags.getGenericType().getTypeName());

        //     public String describe(String prefix) {
        //        return prefix + " " + name + ", возраст " + age;
        //    }
        Method describe = catClass.getMethod("describe", String.class);
        System.out.println("Метод " + describe.getName());
        System.out.println("Параметр " + describe.getParameterTypes()[0].getSimpleName());
        System.out.println("Результат " + describe.getReturnType().getSimpleName());
        System.out.println(describe.invoke(cat, "Кот"));


    }

}
