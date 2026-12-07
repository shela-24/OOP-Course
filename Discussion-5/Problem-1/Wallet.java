class Wallet {

    private double balance;

    Wallet(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        this.balance = this.balance + amount;
    }

    void withdraw(double amount) {
        this.balance = this.balance - amount;
    }

    double getBalance() {
        return balance;
    }
}

public class Main {

    public static void main(String[] args) {

        Wallet w1 = new Wallet(1000);
        Wallet w2 = new Wallet(2000);

        w1.deposit(500);
        w2.withdraw(300);

        System.out.println("Wallet 1: " + w1.getBalance());
        System.out.println("Wallet 2: " + w2.getBalance());
    }
}