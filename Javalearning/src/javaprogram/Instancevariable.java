package javaprogram;

public class Instancevariable {
	String name;
	int age;
	public void setDetails(String n,int a) {
		name=n;
		age=a;
	}
	public void displayDetails() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
	}
	public static void main(String[] args) {
		Instancevariable s1=new Instancevariable();
		s1.setDetails("pooja",21);
		s1.displayDetails();
	}

}
