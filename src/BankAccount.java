public abstract class BankAccount implements Transferable {

    protected String owner;
    protected double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(owner + ": deposited " + amount);
        }
        else {
            System.out.println("Amount must be more than 0");
        }
    }

    public abstract void getMoney(double amount);

    public void showInfo() {
        System.out.println(owner + " | balance: " + balance);
    }

    @Override
    public void transferTo(BankAccount other, double amount) {
        if (other == null) {
            System.out.println("Other account does not exist");
            return;
        }

        double before = balance;
        getMoney(amount);

        if (balance < before) {
            other.addMoney(amount);
            System.out.println("Transfer completed");
        } else {
            System.out.println("Transfer failed");
        }
    }
}
