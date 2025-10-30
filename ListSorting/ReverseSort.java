package ListSorting;

import java.util.Collections;
import java.util.ArrayList;

public class ReverseSort {
	
	public static void main(String[] args) {
		ArrayList<String> myNumbers = new ArrayList<String>();
		
		myNumbers.add("27");
		myNumbers.add("78");
		myNumbers.add("87");
		myNumbers.add("1");
		
		Collections.sort(myNumbers,Collections.reverseOrder());
		
		for(String i : myNumbers) {
			System.out.println(i);
		}
		
		
	}

}
