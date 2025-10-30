package LinkedList;
import java.util.ArrayList;
public class addLast {

	public static void main(String[] args) {
		ArrayList<String> cricket = new ArrayList<String>();
		cricket.add("Sachin");
		cricket.add("Yuvaraj singh");
		cricket.add("MS Dhoni");
		cricket.add("Rohit Sharma");
		cricket.add("Virat kohil");
		cricket.add("S Lyer");
		
		cricket.addLast("S Gill");
		
		for(String i : cricket) {
			System.out.println(i);
		}
	}
}
