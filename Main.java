
class Vehicle {
    String brand;
    int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void showVehicleInfo() {
        System.out.println("Brand: " + brand + ", Max Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    public Car(String brand, int speed) {
        super(brand, speed);
    }

    public void playMusic() {
        System.out.println(brand + " car is playing music on the stereo.");
    }
}

class Bike extends Vehicle {
    public Bike(String brand, int speed) {
        super(brand, speed);
    }

    public void kickStart() {
        System.out.println(brand + " bike has been kick-started.");
    }
}

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Honda", 180);
        myCar.showVehicleInfo();
        myCar.playMusic();

        System.out.println("---");

        Bike myBike = new Bike("Yamaha", 140);
        myBike.showVehicleInfo();
        myBike.kickStart();
    }
}
