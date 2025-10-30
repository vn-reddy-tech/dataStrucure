package LinkedHashset;

import java.util.TreeSet;

public class remove {
	
	public static void main(String[] args) {
		TreeSet<String> cricket = new TreeSet<String>();
		cricket.add("Rohit Sharme");
		cricket.add("Virat kohil");
		cricket.add("boom boom");
		cricket.add("jadaza");
		cricket.add("Rohit Sharme");
		
		cricket.remove("jadaza");
		
		for(String i : cricket) {
			System.out.println(i);
		}
		
		
		
	}
	
	

}
