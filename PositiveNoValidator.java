public class PositiveNoValidator {
    public static void main(String[] args) {
        int number = -5;

        if (number < 0) {
            throw new IllegalArgumentException("Number must be positive.");
        } else {
            System.out.println("The number is positive: " + number);
        }
        }
    }

