package examples;
import java.util.HashSet;
public class Hashset {
	
	public static void main(String[] args) {
		HashSet<String> anime = new HashSet<String>();
		anime.add("Dragon ball");
		anime.add("One piece");
		anime.add("Naruto");
		anime.add("Bleach");
		anime.add("One piece");
		
		for (String i : anime) {
			System.out.println(i);
		}
		
	}

}
