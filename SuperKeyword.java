public class SuperKeyword {
    public static void main(String[] args) {
        Derived obj = new Derived(10, 20, 30, 40);
        obj.display();
    }
}

class Base {
    Base() {
        System.out.println("inside base default constructor");
    }

    Base(int x, int y) {
        System.out.println("inside base parameterized constructor");
    }

    void display() {
        System.out.println("inside base display");
    }
}

class Derived extends Base {
    Derived() {
        System.out.println("inside derived default constructor");
    }

    Derived(int x, int y, int a, int b) {
        super(a, b); 
        System.out.println("inside derived parameterized constructor");
    }

    void display() {
        super.display(); 
        System.out.println("inside derived display");
    }
}