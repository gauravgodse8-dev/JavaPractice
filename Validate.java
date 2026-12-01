class Student {
    int rollno;
    int marks;

    Student(int rollno, int marks) {

        if (rollno <= 0) {
            throw new IllegalArgumentException("Roll number must be positive");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        this.rollno = rollno;
        this.marks = marks;
    }
}

public class Validate {
    public static void main(String[] args) {

        try {
            Student s1 = new Student(101, 85);

            System.out.println("Roll No: " + s1.rollno);
            System.out.println("Marks: " + s1.marks);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}