class Student {
    private String name; 

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }
}

public class encapsulation {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Stella");              // pakai setter
        System.out.println(s.getName()); // pakai getter
    }
}
