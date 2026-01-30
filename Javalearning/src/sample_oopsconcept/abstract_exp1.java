package sample_oopsconcept;
abstract class Name{
	
abstract void work();
	void attendmeeting() {
		System.out.println("The employee is attending a meeting.");
	}
}
class developer extends Name {
	void work() {
	System.out.println("The developer is writting code.");
}
	
	void debugcode() {
	System.out.println("The developer is debugging code.");
	}
		
}
class manager extends Name {
	void work() {
		System.out.println(" The manager is managing the team. ");
	}
	void makeDecision() {
		
		System.out.println("The manager is making a decision.");
	}
}
public class abstract_exp1{
	public static void main(String[] args) {
		developer dev=new developer();
		manager mgr=new manager();
		System.out.println("developer:");
	dev.work();
	dev.attendmeeting();
	dev.debugcode();
	System.out.println("\n manager:");
	mgr.work();
	mgr.makeDecision();
	mgr.attendmeeting();
	}
 } 
	
	
	

 
