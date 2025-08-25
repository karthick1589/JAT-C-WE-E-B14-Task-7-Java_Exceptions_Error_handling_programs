package Task_7;

import java.util.Scanner;

public class Task7_Q3 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     try {
         System.out.print("Enter your age: ");
         int age = sc.nextInt();

         if (age < 18) {
             throw new InvalidAgeException("Invalid Age: You must be at least 18 years old.");
         } else {
             System.out.println("Valid Age. You are eligible!");
         }
     } catch (InvalidAgeException e) {
         System.out.println("Error: " + e.getMessage());
     } finally {
         sc.close();
     }
 }
}