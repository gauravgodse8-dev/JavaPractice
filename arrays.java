public class arrays {
    public static void main(String[] args) {
        int[] marks = {10, 20, 30, 40, 50};
        System.out.println("Array elements:");
        int sum = 0;
        int min = marks[0];
        int max = marks[0];

        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
            sum += marks[i];
            if (marks[i] < min) {
                min = marks[i];
            }
            if (marks[i] > max) {
                max = marks[i];
            }
        }

        double average = (double) sum / marks.length;
        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }
}
//922422