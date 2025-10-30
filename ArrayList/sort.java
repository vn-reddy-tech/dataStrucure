package ArrayList;
import java.util.ArrayList;
import java.util.Collections;

public class sort {

	
	public static void main(String[] args) {
		ArrayList<String> anime = new ArrayList<String>();
		anime.add("One piece");
		anime.add("Demon slayer");
		anime.add("Bleach");
		anime.add("my Hero acadamy");
		
		Collections.sort(anime);
		for(String i : anime) {
			System.out.println(i);
		}


	}
}
