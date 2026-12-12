
import java.util.Scanner;

public class StudentAssessment {

    static Scanner sc = new Scanner(System.in);

    static String[] subjects = {
        "Java",
        "Database",
        "Web Technology",
        "Computer Networks",
        "Software Testing"
    };

    // Calculate total marks
    static int calculateTotal(int[] marks) {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    // Calculate average
    static double calculateAverage(int total) {
        return total / 5.0;
    }

    // Check pass or fail
    static boolean checkPass(int[] marks) {

        for (int mark : marks) {
            if (mark < 35) {
                return false;
            }
        }

        return true;
    }

    // Calculate grade
    static String calculateGrade(double average, boolean passed) {

        if (!passed) {
            return "F";
        }

        if (average >= 85) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 55) {
            return "C";
        } else {
            return "D";
        }
    }

    // Find highest and lowest subject
    static void findHighestLowest(int[] marks) {

        int highest = marks[0];
        int lowest = marks[0];

        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 1; i < marks.length; i++) {

            if (marks[i] > highest) {
                highest = marks[i];
                highestIndex = i;
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowestIndex = i;
            }
        }

        System.out.println("Highest Subject: "
                + subjects[highestIndex] + " (" + highest + ")");

        System.out.println("Lowest Subject : "
                + subjects[lowestIndex] + " (" + lowest + ")");
    }

    public static void main(String[] args) {

        double classTotal = 0;

        // Process 10 students
        for (int student = 1; student <= 10; student++) {

            System.out.println("\n========== STUDENT "
                    + student + " ==========");

            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();

            while (name.isEmpty()) {
                System.out.print("Name cannot be blank. Enter again: ");
                name = sc.nextLine().trim();
            }

            int[] marks = new int[5];

            // Accept marks for 5 subjects
            for (int i = 0; i < 5; i++) {

                while (true) {

                    System.out.print("Enter marks for "
                            + subjects[i] + ": ");

                    if (sc.hasNextInt()) {

                        marks[i] = sc.nextInt();

                        if (marks[i] >= 0 && marks[i] <= 100) {
                            break;
                        }

                    } else {
                        sc.next();
                    }

                    System.out.println(
                            "Invalid marks! Enter marks between 0 and 100.");
                }
            }

            sc.nextLine();

            // Calculations
            int total = calculateTotal(marks);

            double average = calculateAverage(total);

            boolean passed = checkPass(marks);

            String grade = calculateGrade(average, passed);

            classTotal += average;

            // Display result
            System.out.println("\n========== RESULT ==========");

            System.out.println("Student Name : " + name);

            System.out.println("Total Marks  : " + total + "/500");

            System.out.printf("Average      : %.2f%n", average);

            System.out.println("Status       : "
                    + (passed ? "PASS" : "FAIL"));

            System.out.println("Grade        : " + grade);

            findHighestLowest(marks);

            System.out.println("============================");
        }

        // Calculate class average
        double classAverage = classTotal / 10;

        System.out.println("\n========== CLASS RESULT ==========");

        System.out.printf("Class Average: %.2f%n", classAverage);

        System.out.println("Total Students: 10");

        System.out.println("=================================");

        sc.close();
    }
}
