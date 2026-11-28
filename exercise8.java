class StudentPercentage {
    public static void main(String[] args) {

        int s1 = 80;
        int s2 = 75;
        int s3 = 85;
        int s4 = 70;
        int s5 = 90;
        int s6 = 80;

        int total = s1 + s2 + s3 + s4 + s5 + s6;

        double percentage = (total / 600.0) * 100;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage);
    }
}