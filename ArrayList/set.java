package ArrayList;
import java.util.ArrayList;
public class set {

	
	public static void main(String[] args) {
		ArrayList<String> anime = new ArrayList<String>();
		anime.add("One piece");
		anime.add("Demon slayer");
		anime.add("Bleach");
		anime.add("my Hero acadamy");
		
		System.out.println(anime.set(0,"Dargon ball"));
		System.out.println(anime.set(2, "Naruto"));


	}
}
