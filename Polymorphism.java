class Payement {
     void pay(double amount) {
        System.out.println("Generic Payement:" + amount);
    }
}

class CardPayement extends Payement {
    @Override
    void pay(double amount) {
        System.out.println("paid by card: " + amount);
    }
}

class UPI extends Payement {
    @Override
    void pay(double amount) {
        System.out.println("paid by UPI: " + amount);
    }
}

public class Polymorphism {
    public static void main(String[] args) {
       Payement payement;
       payement = new CardPayement();
        payement.pay(15000);        
    }
}