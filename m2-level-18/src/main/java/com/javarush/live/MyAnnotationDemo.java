package com.javarush.live;

import java.lang.annotation.*;

public class MyAnnotationDemo {

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @Inherited
    @Documented
    public @interface MyAnnotation {
        String name() default "";
        int value();
    }

    @MyAnnotation(7)
    static class Parent { }

    static class Chaild extends Parent {}

    public static void main(String[] args) {
        MyAnnotation parent = Parent.class.getAnnotation(MyAnnotation.class);
        System.out.printf("Parent: value=%d, name=\"%s\"%n", parent.value(), parent.name());

        MyAnnotation inherited = Chaild.class.getAnnotation(MyAnnotation.class);
        System.out.println("Child.getAnnotation: " + inherited.value());
        System.out.println("Child.getDeclaredAnnotation: " + Chaild.class.getDeclaredAnnotation(MyAnnotation.class));


    }



}
