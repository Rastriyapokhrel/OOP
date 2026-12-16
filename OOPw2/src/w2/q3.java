package w2;
class Animal{
	void sound() {
		System.out.println("Animal sound");
	}
}
class dog extends Animal{
	void sound() {
		System.out.println("Bark");
	}
}
class cat extends Animal{
	void sound() {
		System.out.println("Meow");
	}
}

public class q3 {
	public static void main(String[] args) {
		dog d =  new dog();
		cat c = new cat();
		
		d.sound();
		c.sound();
	}

}
