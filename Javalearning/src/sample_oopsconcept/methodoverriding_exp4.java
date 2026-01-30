package sample_oopsconcept;

public class methodoverriding_exp4 {
	String name;
	methodoverriding_exp4(String name) {
		this.name= name;
	}
	void displayDetails() {
		String name="Local Name";
		System.out.println("Local Name:"+name);
		System.out.println("Instance Name:"+ this.name);
	}
	public static void main(String[] args) {
		methodoverriding_exp4 emp= new methodoverriding_exp4("poojitha");
		emp.displayDetails();
	}
}
