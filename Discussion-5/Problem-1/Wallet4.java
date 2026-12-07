class Wallet {

    private double balance;
    private String lastWithdrawMode = "NONE";

    Wallet(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    // Normal withdrawal
    void withdraw(double amount) {

        balance -= amount;
        lastWithdrawMode = "NORMAL";
    }

    // Withdrawal with mode
    void withdraw(double amount, String mode) {

        if (mode.equals("ATM") || mode.equals("ONLINE")) {

            balance -= amount;
            lastWithdrawMode = mode;

        } else {
            System.out.println("Invalid withdrawal mode!");
        }
    }

    double getBalance() {
        return balance;
    }

    String getLastWithdrawMode() {
        return lastWithdrawMode;
    }
}

public class Wallet4{

    public static void main(String[] args) {

        Wallet w1 = new Wallet(5000);

        w1.withdraw(500);

        System.out.println("Balance: " + w1.getBalance());
        System.out.println("Last Mode: " + w1.getLastWithdrawMode());

        w1.withdraw(1000, "ATM");

        System.out.println("Balance: " + w1.getBalance());
        System.out.println("Last Mode: " + w1.getLastWithdrawMode());

        w1.withdraw(500, "ONLINE");

        System.out.println("Balance: " + w1.getBalance());
        System.out.println("Last Mode: " + w1.getLastWithdrawMode());
    }
}