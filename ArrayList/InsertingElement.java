package ArrayList;
import java.util.ArrayList;
public class InsertingElement {

	
	public static void main(String[] args) {
		ArrayList<String> anime = new ArrayList<String>();
		anime.add("One piece");
		anime.add("Demon slayer");
		anime.add("Bleach");
		anime.add("my Hero acadamy");
		
		anime.add(0,"Dargan Ball");
		anime.add(2,"Naruto");
		
		for(String i : anime) {
			System.out.println(i);
		}



	}
}
