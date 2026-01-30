package sample_oopsconcept;

class Integers {
	int a, b;
}
class Add extends Integers{
	int c=a+b;
	void show() {
		System.out.println("A is:" +a+ "B is:" +b);
		System.out.println("C is:" +(a+b));
	}
}
public class inheritance_example2 {
	public static void main(String args[]) {
		Add obj= new Add();
		obj.a=20;
		obj.b=30;
	}
	   

}
