public class StudentResult {
    String studentName;
    int rollNumber;
    double marks;

    StudentResult(String studentName, int rollNumber, double marks) {
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    void displayResult() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        StudentResult student = new StudentResult("Alice", 101, 85.5);
        student.displayResult();
    }
}
