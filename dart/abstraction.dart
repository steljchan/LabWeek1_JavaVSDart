// Abstract class
abstract class Shape {
  void draw();
}

// Child class
class Circle extends Shape {
  @override
  void draw() {
    print("Drawing Circle");
  }
}

void main() {
  Shape s = Circle();
  s.draw();
}
