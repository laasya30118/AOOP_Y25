
class CurrentAccount extends BankAccount {

    private double overdraftLimit = 5000;

    CurrentAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Current Account withdrawal successful: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}
