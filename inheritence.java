
public class inheritence {
    public static void main(String[] args) {

        Derived obj = new Derived();

        obj.fun();

        int res = obj.num2;
        System.out.println("Value of num2: " + res);

        obj.display2();
    }
}

class Base {
    int num1 = 10;
    protected int num2 = 20;

    void display() {
        System.out.println("inside display");
    }

    void fun() {
        System.out.println("inside fun");
    }
}

class Derived extends Base {
    int num3 = 30;
    int num4 = 40;

    void display2() {
        System.out.println("inside display2: " + num2);
    }

    void fun2() {
        System.out.println("inside fun2");
    }
}
