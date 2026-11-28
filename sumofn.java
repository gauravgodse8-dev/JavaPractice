public class sumofn {
    public static void main(String[] args) {
        int n = 11; // You can change this value to calculate the sum of a different number
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("The sum of the first " + n + " natural numbers is: " + sum);
    }
}
