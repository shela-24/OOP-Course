class wallet {

    private double balance;

    wallet(double balance) {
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

public class Wallet1 {

    public static void main(String[] args) {

        wallet w1 = new wallet(1000);
        wallet w2 = new wallet(2000);

        w1.deposit(500);
        w2.withdraw(300);

        System.out.println("Wallet 1: " + w1.getBalance());
        System.out.println("Wallet 2: " + w2.getBalance());
    }
}