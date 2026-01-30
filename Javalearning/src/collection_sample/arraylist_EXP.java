package collection_sample;
import java.util.ArrayList;

public class arraylist_EXP {
	public static void main(String[] args) {
		ArrayList<String> colors=new ArrayList<>();
		colors.add("Red");
		colors.add("Green");
		colors.add("Blue");
		colors.add("Yellow");
		System.out.println("Colors:"+colors);
		System.out.println("First color:"+colors.get(0));
		colors.set(1,"Purple");
		System.out.println("Update colors:"+colors);
		colors.remove(2);
		System.out.println("Colors after removal"+colors);
		System.out.println("Does colors contain 'Yellow'?"+colors.contains("Yellow"));
		System.out.println("Size of colors:"+colors.size()); 
		colors.clear();
		System.out.println("Colors after clearing:"+colors);
		
	}

}
