class Wallet {

    private double balance;

    private static int counter = 0;
    private final int id;

    Wallet() {
        this(0);
    }

    Wallet(double balance) {
        this.balance = balance;
        this.id = ++counter;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        balance -= amount;
    }

    double getBalance() {
        return balance;
    }

    int getId() {
        return id;
    }
}

public class Wallet3 {

    public static void main(String[] args) {

        Wallet w1 = new Wallet();
        Wallet w2 = new Wallet(1000);
        Wallet w3 = new Wallet(2000);

        System.out.println("Wallet 1 ID: " + w1.getId());
        System.out.println("Wallet 1 Balance: " + w1.getBalance());

        System.out.println("Wallet 2 ID: " + w2.getId());
        System.out.println("Wallet 2 Balance: " + w2.getBalance());

        System.out.println("Wallet 3 ID: " + w3.getId());
        System.out.println("Wallet 3 Balance: " + w3.getBalance());
    }
}