package List;
import java.util.ArrayList;
public class NumberArrayList {

	
	public static void main(String[] args) {
		ArrayList<Integer> anime = new ArrayList<Integer>();
		anime.add(10);
		anime.add(9);
		anime.add(8);
		anime.add(7);
		
		for(Integer i : anime) {
			System.out.println(i);
		}



	}
}
