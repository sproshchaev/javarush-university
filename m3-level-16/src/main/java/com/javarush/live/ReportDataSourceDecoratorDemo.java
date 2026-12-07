package com.javarush.live;

public class ReportDataSourceDecoratorDemo {

    interface DataSource {
        void writeData(String data);
    }

    static final class ConsoleDataSource implements DataSource {

        @Override
        public void writeData(String data) {
            System.out.println("Записано: " + data);
        }
    }

    static final class PrefixDecorator implements DataSource {

        private final DataSource source;

        PrefixDecorator(DataSource source) {
            this.source = source;
        }

        @Override
        public void writeData(String data) {
            source.writeData("[ОТЧЕТ] " + data);
        }
    }

    static final class LoggingDecorator implements DataSource {

        private final DataSource source;

        LoggingDecorator(DataSource source) {
            this.source = source;
        }

        @Override
        public void writeData(String data) {
            System.out.println("Журнал: " + data);
            source.writeData(data);
        }
    }

    public static void main(String[] args) {
        DataSource console = new ConsoleDataSource();
        DataSource logFirst = new LoggingDecorator(new PrefixDecorator(console));
        logFirst.writeData("Продажи за май");

        DataSource prefixFirst = new PrefixDecorator(new LoggingDecorator(console));
        prefixFirst.writeData("Продажи за май");
    }

}
