public class Demo {
    public static void main(String[] args) {
    int res = 0;
    Demo2 obj = new Demo2();
    res = obj.num3;
    Demo1 d1 = new Demo1();
    int res = 0;
    res = obj2.num1;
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