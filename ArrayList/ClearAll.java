package ArrayList;
import java.util.ArrayList;
public class ClearAll {

	
	public static void main(String[] args) {
		ArrayList<String> anime = new ArrayList<String>();
		anime.add("One piece");
		anime.add("Demon slayer");
		anime.add("Bleach");
		anime.add("my Hero acadamy");
		
		anime.clear();
		
		System.out.println(anime);

	}
}
