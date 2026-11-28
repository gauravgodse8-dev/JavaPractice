public class simplemenu {
    public static void main(String[] args) {
        int choice = 2; 

        switch (choice) {
            case 1:
                System.out.println("VadaPav");
                break;
            case 2:
                System.out.println("Chowmin");
                break;
            case 3:
                System.out.println("Panipuri");
                break;
            default:
                System.out.println("Invalid choice. Please select a valid option.");
        }
    }
}
