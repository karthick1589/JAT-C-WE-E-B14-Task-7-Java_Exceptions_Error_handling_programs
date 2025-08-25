package Task_7;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Task7_Q4 {
	public static void readFileWithTryWithResources(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            
            String line;
            System.out.println("\n--- File Contents ---");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("--- End of File ---\n");
            
        } catch (FileNotFoundException e) {
            System.err.println("Error: File '" + filename + "' not found!");
            System.err.println("Please check the file path and try again.");
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
    
    public static void readFileThrowException(String filename) throws FileNotFoundException, IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the filename to read: ");
        String filename = scanner.nextLine();
        
        readFileWithTryWithResources(filename);
        
        scanner.close();
    }
}
