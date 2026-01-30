package collection_sample;
import java.util.HashMap;
import java.util.Iterator;

public class hashMP_EXP3 {
	public static void main(String[] args) {
		HashMap<String, String>colors = new HashMap<>();
		colors.put("Apple","red");
		colors.put("grapes", "green");
		colors.put("pine apple","Yellow");
		colors.put("watermillon","green");
		System.out.println("Colors:");
		Iterator<String>iterator=colors.keySet().iterator();
		while (iterator.hasNext()) {
			String key=iterator.next();
			System.out.println(key+":"+colors.get(key));
		}
	}

}
