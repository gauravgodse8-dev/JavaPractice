public class ParseNumber {
    public static void main(String[] args) {
        String input = "1268";
        try {
            int number = Integer.parseInt(input);
            System.out.println(number);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        } finally {
            System.out.println("Input processing completed.");
        }
    }
}
