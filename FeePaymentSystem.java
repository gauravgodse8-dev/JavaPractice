
import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

public class FeePaymentSystem {

    static Scanner sc = new Scanner(System.in);

    // Method 1: Input Validation
    static double validatePayment(double fee, double totalPaid)
            throws InvalidPaymentException {

        System.out.print("Enter amount to pay: ");
        String input = sc.nextLine();

        double payment;

        try {
            payment = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new InvalidPaymentException(
                "Invalid input! Please enter a numeric value."
            );
        }

        if (payment < 0) {
            throw new InvalidPaymentException(
                "Negative payment is not allowed."
            );
        }

        if (payment == 0) {
            throw new InvalidPaymentException(
                "Payment must be greater than zero."
            );
        }

        double outstanding = fee - totalPaid;

        if (payment > outstanding) {
            throw new InvalidPaymentException(
                "Payment exceeds outstanding fee of Rs. " + outstanding
            );
        }

        return payment;
    }

    // Method 2: Payment Calculation
    static double calculatePayment(double totalPaid, double payment) {
        return totalPaid + payment;
    }

    // Method 3: Receipt Display
    static void displayReceipt(String id, String name,
                               double fee, double totalPaid) {

        double balance = fee - totalPaid;

        String status;

        if (balance == 0) {
            status = "Paid";
        } else if (totalPaid > 0) {
            status = "Partially Paid";
        } else {
            status = "Pending";
        }

        System.out.println("\n====== PAYMENT RECEIPT ======");
        System.out.println("Student ID    : " + id);
        System.out.println("Student Name  : " + name);
        System.out.println("Course Fee    : Rs. " + fee);
        System.out.println("Total Paid    : Rs. " + totalPaid);
        System.out.println("Balance       : Rs. " + balance);
        System.out.println("Payment Status: " + status);
        System.out.println("=============================");
    }

    public static void main(String[] args) {

        System.out.println("===== FEE PAYMENT SYSTEM =====");

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        double fee;

        // Validate course fee
        while (true) {
            System.out.print("Enter Course Fee: ");

            try {
                fee = Double.parseDouble(sc.nextLine());

                if (fee <= 0) {
                    System.out.println(
                        "Course fee must be greater than zero."
                    );
                    continue;
                }

                break;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }

        double totalPaid = 0;

        // Multiple Installments
        while (totalPaid < fee) {

            try {
                double payment = validatePayment(fee, totalPaid);

                totalPaid = calculatePayment(totalPaid, payment);

                System.out.println("Payment successful!");

                displayReceipt(id, name, fee, totalPaid);

                if (totalPaid < fee) {
                    System.out.print(
                        "\nDo you want to pay another installment? (yes/no): "
                    );

                    String choice = sc.nextLine();

                    if (!choice.equalsIgnoreCase("yes")) {
                        break;
                    }
                }

            } catch (InvalidPaymentException e) {
                System.out.println("Payment Error: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }

        System.out.println("\nThank you for using Fee Payment System!");
        displayReceipt(id, name, fee, totalPaid);

        sc.close();
    }
}
