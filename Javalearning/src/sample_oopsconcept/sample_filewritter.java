package sample_oopsconcept;
import java.io.FileWriter;
import java.io.IOException;

public class sample_filewritter {
	public static void main(String[] args) {
		try {
			FileWriter writer=new FileWriter("example.txt");
			writer.write("Hello, World!\n");
			writer.write("This is an example text.");
			writer.close();
			System.out.println("File written successfully.");
		}
		catch (IOException e) {
			System.out.println("Error writing file:"+ e.getMessage());
		}
	}
}