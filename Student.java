
class Student {
    String name;
    int rollNumber;
    String branch;

    Student(String n, int r, String b) {
        name = n;
        rollNumber = r;
        branch = b;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 101, "Computer");
        Student s2 = new Student("Priya", 102, "IT");

        s1.displayDetails();
        s2.displayDetails();
    }
}
