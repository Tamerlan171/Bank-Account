public class CreditAccount extends BankAccount {

    private double limit;

    public CreditAccount(String owner, double balance, double limit) {
        super(owner, balance);
        this.limit = limit;
    }

    @Override
    public void getMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be more than 0");
        }
        else if (balance - amount < -limit) {
            System.out.println("Credit limit exceeded");
        }
        else {
            balance -= amount;
            System.out.println(owner + ": get " + amount);
        }
    }

    @Override
    public void showInfo() {
        System.out.println(owner + " | balance: " + balance + " | limit: " + limit);
    }
}
