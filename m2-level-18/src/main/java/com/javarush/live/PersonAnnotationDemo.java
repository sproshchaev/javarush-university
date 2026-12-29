package com.javarush.live;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public class PersonAnnotationDemo {

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface Person {
        String name() default "";
        int live();
        int strength();
        int magic() default 0;
        int attack() default 0;
        int defense();
    }

    @Person(live = 10, strength = 100, magic = 50, attack = 20, defense = 10)
    static class Elf {}

    @Person(name = "Следопыт", live = 80, strength = 7, defense = 12)
    static class Ranger{ }

    static void describe(Class<?> type) {
        Person person = type.getAnnotation(Person.class);
        if (person == null) {
            System.out.println(type.getSimpleName() + ": аннотация @Person недоступна!");
            return;
        }

        String name = person.name().isEmpty() ? type.getSimpleName() : person.name();
        System.out.printf("%s: здоровье=%d, сила=%d,  магия=%d, атака=%d, защита=%d%n",
                name, person.live(), person.strength(), person.magic(), person.attack(), person.defense());
    }

    public static void main(String[] args) {
        describe(Elf.class);
        describe(Ranger.class);
    }
}
