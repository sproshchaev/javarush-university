package com.javarush.live;

public class FactoryMethodLive {

    interface Task {
        void execute();
    }

    static class IoTask implements Task {
        @Override
        public void execute() {
            System.out.println("IO-задача: имитация чтения настроек");
        }
    }

    static class ComputeTask implements Task {
        @Override
        public void execute() {
            System.out.println("Вычислительная задача: " + (6 * 7));
        }
    }

    abstract static class TaskFactory {
        abstract Task createTask();

        void runInThread() throws InterruptedException {
            Task task = createTask();
            Thread worker = new Thread(task::execute);
            worker.start();
            worker.join();
        }
    }

    static class IoTaskFactory extends TaskFactory {
        @Override
        Task createTask() {
            return new IoTask();
        }
    }

    static class ComputeTaskFactory extends TaskFactory {
        @Override
        Task createTask() {
            return new ComputeTask();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        new IoTaskFactory().runInThread();
        new ComputeTaskFactory().runInThread();
    }

}
