package ArrayList;
import java.util.ArrayList;
public class Remove {

	
	public static void main(String[] args) {
		ArrayList<String> anime = new ArrayList<String>();
		anime.add("One piece");
		anime.add("Demon slayer");
		anime.add("Bleach");
		anime.add("my Hero acadamy");
		
		System.out.println(anime.remove(3));
		System.out.println(anime.remove(0));



	}
}
