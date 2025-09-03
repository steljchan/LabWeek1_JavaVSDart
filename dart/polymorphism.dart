// Parent class
class Animal {
  void sound() => print("Animal makes a sound");
}

// Child classes
class Cat extends Animal {
  @override
  void sound() => print("Meow");
}

class Dog extends Animal {
  @override
  void sound() => print("Gukguk");
}

class Bird extends Animal {
  @override
  void sound() => print("Cuit cuit");
}

void main() {
  Animal cat = Cat();
  Animal dog = Dog();
  Animal bird = Bird();

  cat.sound(); // Output: Meow
  dog.sound(); // Output: Gukguk
  bird.sound(); // Output: Cuit cuit
}
