package Task_7;

import java.util.*;

public class Task7_Q7 {
    public static void main(String[] args) {
        // Create a List of Strings
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Grapes");

        // Print List
        System.out.println("List: " + list);

        // Convert List to Array
        String[] array = list.toArray(new String[0]);

        // Print Array
        System.out.println("Array elements:");
        for (String element : array) {
            System.out.println(element);
        }
    }
}
