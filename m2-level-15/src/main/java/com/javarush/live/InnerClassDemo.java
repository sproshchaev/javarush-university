package com.javarush.live;

public class InnerClassDemo {

    private static class Book {
        private final String title;

        Book(String title) {
            this.title = title;
        }


        class Chapter {
            private final String title;

            Chapter(String title) {
                this.title = title;
            }

            String describe() {
                return Book.this.title + " / " + this.title;
            }
        }

    }

    public static void main(String[] args) {
        Book java = new Book("java");
        Book database = new Book("Базы данных");

        Book.Chapter javaIntro = java.new Chapter("Введение");
        Book.Chapter dataBaseIntro = database.new Chapter("Введение");

        System.out.println(javaIntro.describe());
        System.out.println(dataBaseIntro.describe());

    }



}
