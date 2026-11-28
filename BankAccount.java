public class BankAccount {
    String accountHolder;
    double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;}
        }
    

    void displayBalance() {
        System.out.println("Account Holder: " + balance);
    }
}

class BankDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Rohan", 1000.0);
        account.deposit(500.0);
        account.displayBalance();
    }
}       