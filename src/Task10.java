public class Task10 {

    public static void main(String[] args) {

        Computer computer = new Computer();

        computer.start();

        computer = null;

        System.out.println("Computer reference removed");
    }
}
class Computer {

    private static class Processor {

        public void process() {
            System.out.println("Processor is working");
        }
    }

    private Processor processor;

    public Computer() {

        processor = new Processor();

        System.out.println("Computer created");
    }

    public void start() {

        processor.process();

        System.out.println("Computer started");
    }
}

