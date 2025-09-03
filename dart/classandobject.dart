class Person {
  String name;
  int age;

  // Constructor
  Person(this.name, this.age);

  // Method
  void introduce() {
    print("Hi, my name is $name and I am $age years old.");
  }
}

void main() {
  // Membuat object
  Person p1 = Person("Valle", 19);
  Person p2 = Person("Gerrard", 18);

  // Memanggil method object
  p1.introduce();
  p2.introduce();
}
