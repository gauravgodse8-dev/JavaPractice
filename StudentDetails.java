import java.util.Scanner;


public class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your roll number: ");
        int rollno = sc.nextInt();
        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        System.out.println("Student Details:");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollno);
        System.out.println("Marks: " + marks);
        sc.close();
    }
}
