class Calculator {

    double add(double a, double b) {
        return a + b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        double num1 = 20;
        double num2 = 10;

        System.out.println("Addition: " + c.add(num1, num2));

        System.out.println("Subtraction: " + c.subtract(num1, num2));

        System.out.println("Multiplication: " + c.multiply(num1, num2));

        System.out.println("Division: " + c.divide(num1, num2));

        System.out.println("Division by zero: " + c.divide(num1, 0));
    }
}

