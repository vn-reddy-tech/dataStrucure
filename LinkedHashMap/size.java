package LinkedHashMap;

import java.util.LinkedHashMap;

public class size {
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

   System.out.println(capitalCities.size()
); 
   
  }
}