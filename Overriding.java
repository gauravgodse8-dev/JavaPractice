public class Overriding {
    public static void main(String[] args) {
        Derived obj = new Derived();
        obj.display();
    }
}

class Base {
    void display() {
        System.out.println("inside base display");
    }
}

class Derived extends Base {
@Override     
    void display() {
        System.out.println("inside derived display");
    }
}