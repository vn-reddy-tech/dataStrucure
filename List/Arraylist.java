package List;
import java.util.ArrayList;
public class Arraylist {

	
	public static void main(String[] args) {
		ArrayList<String> anime = new ArrayList<String>();
		anime.add("One piece");
		anime.add("Demon slayer");
		anime.add("Bleach");
		anime.add("my Hero acadamy");
		
		for(String i : anime) {
			System.out.println(i);
		}



	}
}
