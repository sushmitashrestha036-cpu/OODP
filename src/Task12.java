public class Task12 {

    public static void main(String[] args) {

        // Creating Engine independently
        Engine engine = new Engine();

        // Passing Engine object to Car
        Car car = new Car(engine);

        // Accessing Car
        car.drive();

        // Setting Car reference to null
        car = null;

        System.out.println("Car reference removed");

        // Engine still exists
        engine.start();
    }
}
class Engine {

    void start() {
        System.out.println("Engine started");
    }
}

class Car {

    private Engine engine;

    // Constructor
    Car(Engine engine) {
        this.engine = engine;
    }

    void drive() {
        engine.start();
        System.out.println("Car is running");
    }
}

