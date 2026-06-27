public class SavingsAccount extends BankAccount {

    public SavingsAccount(String owner, double balance) {
        super(owner, balance);
    }

    @Override
    public void getMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be more than 0");
        }
        else if (amount > balance) {
            System.out.println("Not enough money");
        }
        else {
            balance -= amount;
            System.out.println(owner + ": get " + amount);
        }
    }
}