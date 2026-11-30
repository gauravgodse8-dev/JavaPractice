public class Demo {
    public static void main(String[] args) {

        int res = 0;

        Demo2 obj = new Demo2();
        res = obj.num3;
        System.out.println("Value of num3: " + res);

        Demo1 d1 = new Demo1();
        res = d1.num1;
        System.out.println("Value of num1: " + res);

        System.out.println("Value of num2: " + d1.num2);
        System.out.println("Value of num4: " + obj.num4);

        d1.display();
        d1.fun();

        obj.display2();
        obj.fun2();
    }
}

class Demo1 {
    int num1 = 10;
    int num2 = 20;

    void display() {
        System.out.println("inside display");
    }

    void fun() {
        System.out.println("inside fun");
    }
}

class Demo2 {
    int num3 = 30;
    int num4 = 40;

    void display2() {
        System.out.println("inside display2");
    }

    void fun2() {
        System.out.println("inside fun2");
    }
}
