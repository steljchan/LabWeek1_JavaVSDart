class Vehicle {
    void move() {
        System.out.println("The vehicle is moving");
    }
}

// Child class
class Car extends Vehicle {
    void honk() {
        System.out.println("The car is honking");
    }
}

public class inheritance {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.move();  // ini method dari parent (Vehicle)
        myCar.honk();  // ini method childnya (Car)
    }
}
