class Vehicle {
  void move() {
    print('The vehicle is moving');
  }
}

class Car extends Vehicle {
  void honk() {
    print('The car is honking');
  }
}

void main() {
  var myCar = Car();
  myCar.move(); // ini method dari parent (Vehicle)
  myCar.honk(); // ini method childnya (Car)
}
