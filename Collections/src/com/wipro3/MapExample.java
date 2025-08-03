package com.wipro3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

// We store the data or elements in the form of key / value pair
public class MapExample {

    public static void main(String[] args) {

        // Create a Map of Integer keys and String values
        Map<Integer, String> map = new HashMap<>();

        // Check if map is empty initially
        boolean isEmpty = map.isEmpty();
        System.out.println("Map is Empty: " + isEmpty); // true

        // Add elements to the map
        map.put(101, "Niti");
        map.put(102, "Jiya");

        // Get the size of the map
        int map1size = map.size();
        System.out.println("Map size is : " + map1size); // 2

        // Create a new map and copy elements from original map
        Map<Integer, String> newMap = new HashMap<>();

        // Check again if original map is empty
        boolean isEmpty1 = map.isEmpty();
        System.out.println("Map is Empty: " + isEmpty1); // false

        // Copy all key-value pairs from `map` to `newMap`
        newMap.putAll(map);

        // Display all elements in newMap
        System.out.println("Map elements are: " + newMap);

        // Remove a key-value pair by key
        newMap.remove(102);
        System.out.println("After deletion, the map elements are: " + newMap);

        // Check if a key exists
        System.out.println("Does key 101 exist? " + newMap.containsKey(101));

        // Check if a value exists
        System.out.println("Does value 'Niti' exist? " + newMap.containsValue("Niti"));

        // Iterate over values using an iterator
        Iterator<String> itr = newMap.values().iterator();

        System.out.println("Values in the map:");
        while (itr.hasNext()) {
            String value = itr.next();
            System.out.println(newMap.entrySet());
        }
    }
}
