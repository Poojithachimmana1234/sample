package sample_oopsconcept;

interface printable {
		void print();
}
class Document implements printable {
	public void print() {
				System.out.println("Printing a document.");
	}
}
				class photo implements printable {
					public void print() {
						System.out.println("Printing a photo.");
	
					} 
				}
				public class interfaceEXP {
					public static void main(String[] args) {
						printable doc=new Document();
						printable photo=new photo();
						doc.print();
						photo.print();
						
					}
				}
		


