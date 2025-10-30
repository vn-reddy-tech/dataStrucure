package ArrayList;
import java.util.ArrayList;
public class LoopThrough {

	
	public static void main(String[] args) {
		ArrayList<String> anime = new ArrayList<String>();
		anime.add("One piece");
		anime.add("Demon slayer");
		anime.add("Bleach");
		anime.add("my Hero acadamy");
		anime.add("Dragon ball");
		anime.add("Naruto");
		anime.add("Solo leveling");
		anime.add("JJK");
		
		for(int i = 0; i<anime.size(); i++) {
			System.out.println(i);
		}

	}
}
