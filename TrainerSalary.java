import java.util.Scanner;

public class TrainerSalary
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String name;
        double salary, dailyRate, grossPay;
        double penalty, finalPay, totalPayout = 0;
        double attendance;
        int workingDays, presentDays, paidLeave, payableDays;

        for (int i = 1; i <= 3; i++)
        {
            System.out.println("\n===== TRAINER " + i + " DETAILS =====");

            System.out.print("Enter trainer name: ");
            name = sc.nextLine();

            if (name.trim().isEmpty())
            {
                System.out.println("Invalid name!");
                i--;
                continue;
            }

            System.out.print("Enter base salary: ");
            salary = sc.nextDouble();

            if (salary <= 0)
            {
                System.out.println("Invalid salary!");
                sc.nextLine();
                i--;
                continue;
            }

            System.out.print("Enter working days (1-31): ");
            workingDays = sc.nextInt();

            if (workingDays < 1 || workingDays > 31)
            {
                System.out.println("Invalid working days!");
                sc.nextLine();
                i--;
                continue;
            }

            System.out.print("Enter present days: ");
            presentDays = sc.nextInt();

            System.out.print("Enter approved paid leave: ");
            paidLeave = sc.nextInt();

            if (presentDays < 0 || paidLeave < 0 ||
                presentDays + paidLeave > workingDays)
            {
                System.out.println("Invalid attendance details!");
                sc.nextLine();
                i--;
                continue;
            }

            payableDays = presentDays + paidLeave;

            dailyRate = salary / workingDays;

            attendance = (payableDays * 100.0) / workingDays;

            grossPay = dailyRate * payableDays;

            penalty = 0;

            if (payableDays < workingDays * 0.75)
            {
                penalty = salary * 0.02;
            }

            // Calculate final payable
            finalPay = grossPay - penalty;

            if (finalPay < 0)
            {
                finalPay = 0;
            }

            totalPayout = totalPayout + finalPay;

            System.out.println("\n===== SALARY REPORT =====");

            System.out.println("Trainer Name      : " + name);
            System.out.printf("Daily Rate        : Rs. %.2f%n", dailyRate);
            System.out.println("Payable Days      : " + payableDays);
            System.out.printf("Attendance        : %.2f%%%n", attendance);
            System.out.printf("Gross Payable     : Rs. %.2f%n", grossPay);
            System.out.printf("Penalty           : Rs. %.2f%n", penalty);
            System.out.printf("Final Payable     : Rs. %.2f%n", finalPay);

            System.out.println("=========================");

            sc.nextLine();
        }

        System.out.println("\n===== TOTAL PAYOUT =====");
        System.out.printf("Total Payout: Rs. %.2f%n", totalPayout);

        System.out.println("Thank you!");

        sc.close();
    }
}