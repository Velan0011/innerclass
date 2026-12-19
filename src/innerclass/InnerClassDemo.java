package innerclass;

class Car {
    private String name;

    public Car(String name) {
        this.name = name;
    }

    public void displayCar() {
        System.out.println("Car Name: " + name);
    }

    class Engine {
        private String type;

        public Engine(String type) {
            this.type = type;
        }

        public void displayEngine() {
            System.out.println("Car Name: " + name + ", Engine Type: " + type);
        }
    }
}

public class InnerClassDemo {
    public static void main(String[] args) {
        Car car = new Car("Honda City");
        Car.Engine engine = car.new Engine("Petrol");

        car.displayCar();
        engine.displayEngine();
    }
}