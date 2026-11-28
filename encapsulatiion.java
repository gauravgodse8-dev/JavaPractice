public class encapsulatiion {
    private int age;

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative.");
        }
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        encapsulatiion person = new encapsulatiion();
        person.setAge(18);

        if (person.getAge() < 18) {
            System.out.println("You are a minor.");
        } else {
            System.out.println("You are not a minor, and eligible to vote.");
        }
    }
}
