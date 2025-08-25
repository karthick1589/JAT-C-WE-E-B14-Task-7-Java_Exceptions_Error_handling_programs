package Task_7;

import java.util.ArrayList;

public class Task7_Q5 {
	public static void main(String[] args) {
        // Create an ArrayList of String
        ArrayList<String> list = new ArrayList<>();

        // Add some elements
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Grapes");

        // Display the ArrayList before removing
        System.out.println("ArrayList before removing elements: " + list);

        // Remove all elements using clear()
        list.clear();

        // Display the ArrayList after removing
        System.out.println("ArrayList after removing elements: " + list);
    }
}