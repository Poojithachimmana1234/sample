package sample_oopsconcept;

public class methodoverriding_exp {
	void sound() {
		System.out.println("The animal makes a sound.");
	}
}
class Dog extends methodoverriding_exp{
	void sound() {
		super.sound();
		System.out.println("The dog barks.");
	}                                                                                
}
  class Main {
	public static void main(String[] args) {
		Dog myDog= new Dog();
		myDog.sound();
	}
}
