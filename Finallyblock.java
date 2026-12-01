public class Finallyblock {
    public static void main(String[] args) {
        try{
            int result = 10 / 2;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } finally {
            System.out.println("Program continues after exception handling.");
        }
        }
    }

