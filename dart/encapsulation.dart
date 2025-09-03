class Student {
  String _name = "";

  // Setter
  void setName(String name) => _name = name;

  // Getter
  String getName() => _name;
}

void main() {
  var s = Student();
  s.setName("Stella");
  print(s.getName());
}
