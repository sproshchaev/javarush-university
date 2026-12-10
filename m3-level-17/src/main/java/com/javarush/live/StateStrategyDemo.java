package com.javarush.live;

import java.util.Arrays;
import java.util.Comparator;

public class StateStrategyDemo {

    interface State {
        void publish(Document document);
    }

    static class Document {
        private State state = new Draft();
        void publish() {
            state.publish(this);
        }
    }

    static class Draft implements State {

        @Override
        public void publish(Document document) {
            document.state = new Moderation();
            System.out.println("Документ отправлен на модерацию");
        }
    }

    static class Moderation implements State {

        @Override
        public void publish(Document document) {
            document.state = new Published();
            System.out.println("Документ опубликован");
        }
    }

    static class Published implements State {

        @Override
        public void publish(Document document) {
            System.out.println("Документ уже опубликован");
        }
    }

    static class Sorter {
        private Comparator<Integer> strategy = Comparator.naturalOrder();

        void setStrategy(Comparator<Integer> strategy) {
            this.strategy = strategy;
        }

        Integer[] sort(Integer[] values) {
            Integer[] result = values.clone();
            Arrays.sort(result, strategy);
            return result;
        }
    }

    public static void main(String[] args) {
        Document document = new Document();
        document.publish();
        document.publish();
        document.publish();

        Integer[] values = {3, 1, 2};
        Sorter sorter = new Sorter();
        System.out.println("По возрастанию: " + Arrays.toString(sorter.sort(values)));
        sorter.setStrategy(Comparator.reverseOrder());
        System.out.println("По убыванию: " + Arrays.toString(sorter.sort(values)));

    }

}
