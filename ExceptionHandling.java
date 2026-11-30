public class ExceptionHandling {
    public static void main(String[] args) {
        System.out.println("Starting the program...");
    try {
        int result = 10 / 0; 
        System.out.println("Result: " + result);
    } catch (ArithmeticException e) {
        System.out.println("Error: Division by zero is not allowed.");
    }

    System.out.println("Program continues after exception handling.");
}
}