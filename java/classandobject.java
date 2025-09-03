class Person {
    String name;
    int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method
    public void introduce() {
        System.out.println("Hi, my name is " + name + " and I am " + age + " years old.");
    }
}

class Main {
    public static void main(String[] args) {
        // Membuat object
        Person p1 = new Person("Valle", 19);
        Person p2 = new Person("Gerrard", 18);

        // Memanggil method object
        p1.introduce();
        p2.introduce();
    }
}
