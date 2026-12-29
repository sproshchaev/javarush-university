package com.javarush.live;

import lombok.*;

public class LombokAnnotationDemo {

    @Getter
    @ToString
    @EqualsAndHashCode
    // @NoArgsConstructor
    @AllArgsConstructor
    static class Profile {
        private final String name;
        @Setter
        private int age;

//        Profile(@NonNull String name, int age) {
//            this.name = name;
//            this.age = age;
//        }
    }

    public static void main(String[] args) {

        Profile profile = new Profile("Анна", 20);
        profile.setAge(21);
        System.out.println(profile.getName() + ", " + profile.getAge());
        System.out.println(profile);

        Profile same = new Profile("Анна", 21);
        System.out.println("equals: " + profile.equals(same)); // equals: true
        System.out.println("Совпадение по хэш-коду: " + (profile.hashCode() == same.hashCode())); // Совпадение по хэш-коду: true

    }

}
