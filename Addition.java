public class Addition {
    public static void main(String[] args) {
        int sum = 0;
        Arithmetic obj = new Arithmetic(30, 40);
        sum = obj.addition(10, 20);

        System.out.println("Addition of two numbers is : " + sum);
    }

    class Arithmetic {
        int multiply;
    }
       
}
