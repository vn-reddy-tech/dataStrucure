package LinkedHashset;

import java.util.TreeSet;

public class contains {
	
	public static void main(String[] args) {
		TreeSet<String> cricket = new TreeSet<String>();
		cricket.add("Rohit Sharme");
		cricket.add("Virat kohil");
		cricket.add("boom boom");
		cricket.add("jadaza");
		cricket.add("Rohit Sharme");
		
        System.out.println(cricket.contains("boom boom"));
		
		
		
	}
	
	

}
