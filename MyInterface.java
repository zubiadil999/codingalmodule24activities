interface MyInterface {
    void display();
}

class Demo implements MyInterface {
    public void display() {
        System.out.println("This is My Interface example.");
    }
}

public class MyInterface {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.display();
    }
}