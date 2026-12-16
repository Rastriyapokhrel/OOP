package w2;

interface Flyable {
    void fly();
}

class Animal2 {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

class Eagle extends Animal2 implements Flyable {
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}

public class q4 {
    public static void main(String[] args) {
        Eagle eagle = new Eagle();

        eagle.eat();
        eagle.fly();
    }
}
