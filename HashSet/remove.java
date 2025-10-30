package HashSet;

import java.util.HashSet;

public class remove {
	
	public static void main(String[] args) {
		HashSet<String> cricket = new HashSet<String>();
		cricket.add("Rohit Sharme");
		cricket.add("Virat kohil");
		cricket.add("boom boom");
		cricket.add("jadaza");
		cricket.add("Rohit Sharme");
		
		cricket.remove("boom boom");
		
		for(String i : cricket) {
			System.out.println(i);
		}
		
		
		
	}
	
	

}
