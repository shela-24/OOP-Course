class Wallet {

    private double balance;

    Wallet(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    double getBalance() {
        return balance;
    }
}

public class Wallet5 {
    static void addBonus(Wallet wallet, double amount) {

        wallet.deposit(amount);
    }

    static void swap(Wallet w1, Wallet w2) {

        Wallet temp = w1;
        w1 = w2;
        w2 = temp;

        System.out.println("Inside swap method:");
        System.out.println("Wallet 1: " + w1.getBalance());
        System.out.println("Wallet 2: " + w2.getBalance());
    }

    public static void main(String[] args) {

        Wallet w1 = new Wallet(1000);
        Wallet w2 = new Wallet(2000);


        addBonus(w1, 500);

        System.out.println("After adding bonus:");
        System.out.println("Wallet 1: " + w1.getBalance());

        swap(w1, w2);

        System.out.println("After swap method:");
        System.out.println("Wallet 1: " + w1.getBalance());
        System.out.println("Wallet 2: " + w2.getBalance());
    }
}