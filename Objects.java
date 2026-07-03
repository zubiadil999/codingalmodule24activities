class Student {
    String name = "Ali";
    int age = 20;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Objects {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.display();
        s2.display();
    }
}