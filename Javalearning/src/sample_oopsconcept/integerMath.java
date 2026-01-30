package sample_oopsconcept;
interface integermath {
	int operation(int a, int b);
}
public class integerMath {
	
	public int operateBinary(int a,int b, integermath op) {
		return op.operation(a, b);
	}
	public static void main(String[] args) {
		
		integerMath myApp=new integerMath();
		integermath addition = (a,b)-> a+b;
		integermath subtraction = (a,b) -> a-b;
		System.out.println("40+2=" +myApp.operateBinary(40,2,addition));
		System.out.println("20-10="+ myApp.operateBinary(20,10,subtraction));
	}
}
	


