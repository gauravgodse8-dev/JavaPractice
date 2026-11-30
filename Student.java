
public class Student extends Person2 {
    int rollNumber;
    String branch;

    Student(String name, int age, int rollNumber, String branch) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aarav", 20, 101, "Computer Science");
        s1.display();
    }
}
