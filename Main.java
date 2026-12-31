class Vehicle {
    String type() {
        return "Vehicle";
    }
}

class Driver {
    final String name;

    Driver(String name) {
        this.name = name;
    }
}

// Inheritance: a Car can be used wherever a Vehicle is expected.
class Car extends Vehicle {
    private static class Engine {
        private int starts;

        int start() {
            return ++starts;
        }
    }

    // Composition: each car creates and keeps its own engine.
    private final Engine engine = new Engine();

    // Aggregation: the caller supplies an independently created driver.
    private Driver driver;

    void assignDriver(Driver driver) {
        this.driver = driver;
    }

    void removeDriver() {
        driver = null;
    }

    @Override
    String type() {
        return "Car";
    }

    void drive() {
        if (driver == null) {
            System.out.println("No driver assigned. Engine stays off.");
            return;
        }
        System.out.println(driver.name + " drives. Engine start #" + engine.start());
    }
}

public class Main {
    public static void main(String[] args) {
        Car first = new Car();
        Car second = new Car();
        Vehicle vehicle = first;
        System.out.println("Vehicle type: " + vehicle.type());

        Driver dana = new Driver("Dana");
        first.assignDriver(dana);
        first.drive();
        first.drive();

        first.removeDriver();
        first.drive();
        second.assignDriver(dana);
        second.drive();
    }
}
