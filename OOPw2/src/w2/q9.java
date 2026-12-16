package w2;

interface Runnable {
    void run();
}

class Car3 implements Runnable {
    public void run() {
        System.out.println("Car is running.");
    }
}

public class q9 {
    public static void main(String[] args) {
        Car3 car = new Car3();
        car.run();
    }
}