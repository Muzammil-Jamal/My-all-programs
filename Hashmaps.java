import java.util.HashMap;
    // Hashmaps is a data structure that stores key-value pairs, keys are unique but values can be duplicate, it does not maintain any order ,but is memory efficient Hashmap<key, value>
public class Hashmaps {
    public static void main(String[] args) {
        HashMap<String, Integer> maps = new HashMap<>();
    maps.put("Mehran", 1000);
    maps.put("Civic", 10000);
    maps.put("BMW", 20000);
    maps.put("CHR", 15000);
    maps.put("Mehran", 5000); //it overwrites means it updates automatically
    maps.remove("Mehran");

    System.out.println(maps);
    System.out.println(maps.get("BMW"));
    System.out.println(maps.containsKey("corolla")); // boolean
    System.out.println(maps.containsValue(500)); // boolean
    System.out.println(maps.size());
    System.out.println(maps.keySet());
    // Enhanced For loop or For each loop
    for(String Key : maps.keySet()){ // for(data type of array Variable : array or collection )
        System.out.println(Key + ": $" + maps.get(Key));
    }
    // Normal For loop
    String[] keys = maps.keySet().toArray(new String[0]);
    for(int i = 0; i < keys.length; i++) {
        System.out.println(keys[i] + ": $" + maps.get(keys[i]));
    }   
    }
}
