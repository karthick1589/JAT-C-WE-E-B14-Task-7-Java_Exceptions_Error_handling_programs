package Task_7;

public class Task7_Q2 {

	public static void main(String[] args) {
		try {
            int[] numbers = {10, 20, 30};
            System.out.println("Accessing 4th element: " + numbers[3]); 
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index out of bounds!");
        }
        
        try {
            String text = "Hello";
            System.out.println("Accessing 10th character: " + text.charAt(9)); 
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: String index out of bounds!");
        }

	}

}
