class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Gukguk");
    }
}

class Bird extends Animal {
    @Override
    void sound() {
        System.out.println("Cuit cuit");
    }
}

public class polymorphism {
    public static void main(String[] args) {
        Animal cat = new Cat();   
        Animal dog = new Dog();   
        Animal bird = new Bird(); 

        cat.sound();   // Output: Meow
        dog.sound();   // Output: Gukguk
        bird.sound();  // Output: Cuit cuit
    }
}
