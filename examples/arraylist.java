package examples;

import java.util.ArrayList;
public class arraylist {
	public static void main(String[] args) {
		ArrayList <String> anime = new ArrayList<String>();
		anime.add("One piece");
		anime.add("Narutu");
		anime.add("bleach");
		anime.add("Demon Slayer");
		
		for (String i : anime) {
			System.out.println(i);
		}
	}

}
