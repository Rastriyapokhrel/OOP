package w2;

interface Swimable {
    void swim();
}

interface Flyable1 {
    void fly();
}

class Duck implements Swimable, Flyable1 {
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class q10 {
    public static void main(String[] args) {
        Duck d = new Duck();

        d.swim();
        d.fly();
    }
}