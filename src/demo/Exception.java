package demo;

public class Exception {

	   public static void main(String[] args) {

	        try {

	            int result = 20/0;

	            System.out.println(result);

	        } catch (ArithmeticException e) {

	            System.out.println("Cannot divide by zero.");

	        }

	        System.out.println("Program Continues...");
	    }
}
