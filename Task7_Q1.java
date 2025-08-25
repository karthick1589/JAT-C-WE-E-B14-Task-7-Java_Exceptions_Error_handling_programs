package Task_7;
import java.util.Scanner;

public class Task7_Q1 {
    public static void main(String[] args) {
        Scanner sin = new Scanner(System.in);

        try {
            System.out.print("Enter the first number: ");
            int num1 = sin.nextInt();

            System.out.print("Enter the second number: ");
            int num2 = sin.nextInt();

            int result = num1 / num2;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (Exception e) {
            System.out.println("Error: Invalid input. Please enter integers only.");
        } finally {
            sin.close(); 
        }
    }
}