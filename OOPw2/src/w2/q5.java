package w2;

class Animal3 {
    Animal3() {
        System.out.println("Animal created");
    }
}

class Dog extends Animal3 {
    Dog() {
        super();
        System.out.println("Dog created");
    }
}

public class q5 {
    public static void main(String[] args) {
        Dog d = new Dog();
    }
}