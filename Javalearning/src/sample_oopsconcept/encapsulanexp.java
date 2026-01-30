package sample_oopsconcept;
class Employee{
private String name;
public String getName() {
return name;
}
public void setName(String name) {
	this.name=name;   
}   

public class encapculanexp{
	public static void main(String[] args) { 
		Employee emp=new Employee();
		emp.setName("pooja");
		System.out.println("Name:"+emp.getName());
	}
} 
}

	



