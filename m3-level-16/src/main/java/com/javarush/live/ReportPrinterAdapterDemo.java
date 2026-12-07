package com.javarush.live;

public class ReportPrinterAdapterDemo {

    interface Printer {
        void print(String text);
    }

    static final class EpsonPrinter {
        void printEpson(String text) {
            System.out.println("Принтер Epson печатает: " + text);
        }
    }

    static final class EpsonPrinterAdapter implements Printer {
        private final EpsonPrinter epson;

        EpsonPrinterAdapter(EpsonPrinter epson) {
            this.epson = epson;
        }

        @Override
        public void print(String text) {
            epson.printEpson(text);
        }
    }

    private static void generateReport(Printer printer) {
        printer.print("Ежемесячный отчет");
    }

    public static void main(String[] args) {
        EpsonPrinter epson = new EpsonPrinter();
        generateReport(new EpsonPrinterAdapter(epson));
    }

}
