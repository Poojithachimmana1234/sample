package collection_sample;
import java.util.ArrayList;
import java.util.Collections;

public class calloc_sortEXP {
	public static void main(String[] args) {
		ArrayList<Integer>numbers=new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(90);
		numbers.add(40);
		numbers.add(60);
		System.out.println("Original numbers:"+numbers);
		Collections.sort(numbers);
		System.out.println("Numbers in ascending order:"+numbers);
		Collections.sort(numbers,Collections.reverseOrder());
		System.out.println("Numbers in desending order:"+numbers);
		Collections.reverse(numbers);
		System.out.println("Numbers in reverse order:"+numbers);
	}

} 
