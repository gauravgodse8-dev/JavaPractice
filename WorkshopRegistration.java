import java.util.Scanner;

public class WorkshopRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== WORKSHOP REGISTRATION =====");

            System.out.print("Enter participant name (or EXIT to quit): ");
            String name = sc.nextLine().trim();

            if (name.equalsIgnoreCase("EXIT")) {
                System.out.println("Thank you! Program ended.");
                break;
            }

            while (name.isEmpty()) {
                System.out.print("Name cannot be blank. Enter name: ");
                name = sc.nextLine().trim();

                if (name.equalsIgnoreCase("EXIT")) {
                    break;
                }
            }

            if (name.equalsIgnoreCase("EXIT")) {
                System.out.println("Program ended.");
                break;
            }

            int seats;

            while (true) {
                System.out.print("Enter number of seats (1-20): ");

                if (sc.hasNextInt()) {
                    seats = sc.nextInt();
                    sc.nextLine();

                    if (seats >= 1 && seats <= 20) {
                        break;
                    }
                } else {
                    sc.nextLine();
                }

                System.out.println("Invalid seats! Enter between 1 and 20.");
            }

            int category;

            while (true) {
                System.out.println("1. Student (Rs.1200 per seat)");
                System.out.println("2. Professional (Rs.2000 per seat)");

                System.out.print("Enter ticket category (1 or 2): ");

                if (sc.hasNextInt()) {
                    category = sc.nextInt();
                    sc.nextLine();

                    if (category == 1 || category == 2) {
                        break;
                    }
                } else {
                    sc.nextLine();
                }

                System.out.println("Invalid category! Choose 1 or 2.");
            }

            String earlyBird;

            while (true) {
                System.out.print("Early bird registration? (Y/N): ");
                earlyBird = sc.nextLine().trim();

                if (earlyBird.equalsIgnoreCase("Y") ||
                    earlyBird.equalsIgnoreCase("N")) {
                    break;
                }

                System.out.println("Invalid input! Enter Y or N.");
            }

            double ticketPrice;

            String categoryName;

            if (category == 1) {
                ticketPrice = 1200;
                categoryName = "Student";
            } else {
                ticketPrice = 2000;
                categoryName = "Professional";
            }

            // Calculate subtotal
            double subtotal = seats * ticketPrice;

            // Calculate early bird discount
            double earlyDiscount = 0;

            if (earlyBird.equalsIgnoreCase("Y")) {
                earlyDiscount = subtotal * 0.10;
            }

            // Calculate group discount
            double groupDiscount = 0;

            if (seats >= 5) {
                groupDiscount = (subtotal - earlyDiscount) * 0.05;
            }

            double taxableAmount =
                    subtotal - earlyDiscount - groupDiscount;

            double gst = taxableAmount * 0.18;

            double finalAmount = taxableAmount + gst;

            System.out.println("\n========== WORKSHOP INVOICE ==========");

            System.out.println("Participant Name : " + name);
            System.out.println("Ticket Category  : " + categoryName);
            System.out.println("Number of Seats  : " + seats);

            System.out.printf("Subtotal         : Rs. %.2f%n", subtotal);

            System.out.printf("Early Bird Discount: Rs. %.2f%n",
                    earlyDiscount);

            System.out.printf("Group Discount   : Rs. %.2f%n",
                    groupDiscount);

            System.out.printf("Taxable Amount   : Rs. %.2f%n",
                    taxableAmount);

            System.out.printf("GST (18%%)        : Rs. %.2f%n",
                    gst);

            System.out.printf("Final Payable    : Rs. %.2f%n",
                    finalAmount);

            System.out.println("======================================");
        }

        sc.close();
    }
}
