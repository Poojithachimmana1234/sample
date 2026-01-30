package collection_sample;
import java.util.HashSet;

public class calloc_EXP2 {
	public static void main(String[] args) {
		HashSet<String>colors=new HashSet<>();
		colors.add("Dark green");
		colors.add("Navy blue");
		colors.add("purple");
		colors.add("Orange");
		System.out.println("Colors:"+colors);
		colors.remove("purple");
		System.out.println("Colors after removal:"+colors);
		System.out.println("Traversing the HashSet:");
		for (String color:colors) {
			System.out.println(color);
	     }
	}

}
