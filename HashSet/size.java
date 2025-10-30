package HashSet;

import java.util.HashSet;

public class size {
	
	public static void main(String[] args) {
		HashSet<String> cricket = new HashSet<String>();
		cricket.add("Rohit Sharme");
		cricket.add("Virat kohil");
		cricket.add("boom boom");
		cricket.add("jadaza");
		cricket.add("Rohit Sharme");
		
		for(int i = 1; i <= cricket.size(); i++) {
			System.out.println(i);
		}
		
		
	}
	
	

}
