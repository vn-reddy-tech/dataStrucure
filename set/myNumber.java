package set;

import java.util.HashSet;

public class myNumber {

	
	public static void main(String[] args) {
		HashSet<Integer> anime = new HashSet<Integer>();
		anime.add(10);
		anime.add(9);
		anime.add(8);
		anime.add(7);
		
		for(Integer i : anime) {
			System.out.println(i);
		}



	}
}
