
class Employee {
    int employeeId;
    String name;
    double salary;

    Employee(int id, String n, double s) {
        employeeId = id;
        name = n;
        salary = s;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Amit", 30000);
        Employee e2 = new Employee(102, "Sneha", 45000);

        e1.displayDetails();
        e2.displayDetails();
    }
}

