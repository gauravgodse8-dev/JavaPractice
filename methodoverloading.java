public class methodoverloading {
    static class Arithmetic {
        int addition(int a, int b) {
            return a + b;
        }

        double addition(double a, double b) {
            return a + b;
        }
    }

    public static void main(String[] args) {
        int sum1 = 0;
        double sum2 = 0.0;

        Arithmetic obj = new Arithmetic();
        sum1 = obj.addition(10, 20);
        sum2 = obj.addition(10.5, 20.5);

        System.out.println("Addition of two integers is : " + sum1);
        System.out.println("Addition of two doubles is : " + sum2);
    }
}
