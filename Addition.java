
public class Addition {
    public static void main(String[] args) {

        int sum = 0;

        Arithmetic obj = new Arithmetic(30, 40);
        sum = obj.addition(10, 20);

        System.out.println("Addition of two numbers is : " + sum);
    }
}

class Arithmetic {
    int num1;
    int num2;

    Arithmetic(int a, int b) {
        num1 = a;
        num2 = b;
    }

    int addition(int a, int b) {
        return a + b;
    }
}
