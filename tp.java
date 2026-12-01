class student {
    int rollno;

    student(int rollno) {
        this.rollno = rollno;
    }
}

public class tp {
    public static void main(String[] args) {

        student a = new student(101);
        student b = new student(102);

        a.rollno = 30;
        b.rollno = 40;

        System.out.println(a.rollno);
        System.out.println(b.rollno);
    }
}