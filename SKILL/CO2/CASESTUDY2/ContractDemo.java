
class BasicAccount {

    protected double balance;

    BasicAccount(double balance) {
        this.balance = balance;
    }

    // Precondition: Amount must be positive
    // Postcondition: Balance increases by amount
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        balance += amount;
        System.out.println("Deposit successful");
    }

    public void displayBalance() {
        System.out.println("Balance: " + balance);
    }
}

class PremiumAccount extends BasicAccount {

    PremiumAccount(double balance) {
        super(balance);
    }

    // Same precondition as parent
    @Override
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        balance += amount;
        System.out.println("Premium deposit successful");
    }
}

public class ContractDemo {

    public static void main(String[] args) {

        BasicAccount account = new PremiumAccount(5000);

        account.deposit(2000);
        account.displayBalance();
    }
}
