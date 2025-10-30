package examples;
import java.util.HashMap;
public class hashMap {

	public static void main(String[] args) {
		HashMap<String, String> Characters = new HashMap<String, String>();
		
		Characters.put("One piece", "Luffy");
		Characters.put("Dragon ball", "Goku");
		Characters.put("Naruto", "Minato");
		Characters.put("Attack on titans", "Erin");
		

		
		System.out.println(Characters);
	}
}
