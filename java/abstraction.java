// Abstract class
abstract class Shape {
    abstract void draw();
}

// Child class
class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing Circle");
    }
}

// Main untuk menjalankan
public class abstraction {
    public static void main(String[] args) {
        Shape s = new Circle();
        s.draw(); 
    }
}
