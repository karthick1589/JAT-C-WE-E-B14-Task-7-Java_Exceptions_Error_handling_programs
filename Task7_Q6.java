package Task_7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;


public class Task7_Q6 {
	public static void main(String[] args) {
        
        TreeMap<Integer, String> employees = new TreeMap<>();

        employees.put(103, "John");
        employees.put(101, "Alice");
        employees.put(105, "David");
        employees.put(102, "Carol");
        employees.put(104, "Bob");

        System.out.println("Employees (sorted by employeeId): " + employees);

        Collection<String> names = employees.values();

        List<String> nameList = new ArrayList<>(names);

        Collections.sort(nameList);

        System.out.println("Employee names in alphabetical order:");
        for (String name : nameList) {
            System.out.println(name);
        }
    }
}

