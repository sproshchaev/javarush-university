package com.javarush.live;

public class StaticNestedClassDemo {

    private static class Report {
        private static final String PREFIX = "Отчет";

        private final String title;

        Report(String title) {
            this.title = title;
        }

        static class Formatter {
            String format(String title) {
                return PREFIX + " [" + title + "]";
            }

            String formatReport(Report report) {
                return format(report.title);
            }
        }
    }

    public static void main(String[] args) {
        Report.Formatter formatter = new Report.Formatter();
        System.out.println(formatter.format("Черновик"));

        Report report = new Report("Итоги занятия");
        System.out.println(formatter.formatReport(report));
    }

}
