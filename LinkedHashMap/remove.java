package LinkedHashMap;

import java.util.LinkedHashMap;

public class remove {
  public static void main(String[] args) {
    // Create a HashMap object called capitalCities
    LinkedHashMap<String, String> capitalCities = new LinkedHashMap<String, String>();

    // Add keys and values (Country, City)
    capitalCities.put("England", "London");
    capitalCities.put("India", "New Dehli");
    capitalCities.put("Austria", "Wien");
    capitalCities.put("Norway", "Oslo");
    capitalCities.put("Norway", "Oslo"); // Duplicate
    capitalCities.put("USA", "Washington DC");

    capitalCities.remove("English");
    
    for(String i: capitalCities.keySet()) {
    	System.out.println("key: " + i + " value: " + capitalCities.get(i));
    	}
  }
}