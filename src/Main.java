public class Main {

    public static void main(String[] args) {

        BankAccount acc1 = new SavingsAccount("Maryam", 100);
        BankAccount acc2 = new CreditAccount("Leyla", 50, 200);


        System.out.println("Initial state:");
        acc1.showInfo();
        acc2.showInfo();

        System.out.println("");
        System.out.println("-----------------------------------------");
        System.out.println("");

        try {
            acc1.addMoney(40);
            System.out.println("After deposit:");
            acc1.showInfo();
            acc2.showInfo();

            System.out.println("");
            System.out.println("-----------------------------------------");
            System.out.println("");

            acc1.getMoney(70);
            acc1.showInfo();
            acc2.showInfo();

            System.out.println("");
            System.out.println("-----------------------------------------");
            System.out.println("");

            acc2.getMoney(100);
            acc1.showInfo();
            acc2.showInfo();

            System.out.println("");
            System.out.println("-----------------------------------------");
            System.out.println("");

            acc1.transferTo(acc2, 20);
            acc1.showInfo();
            acc2.showInfo();

            System.out.println("");
            System.out.println("-----------------------------------------");
            System.out.println("");

            System.out.println("Final state:");
            acc1.showInfo();
            acc2.showInfo();
        }
        catch (Exception e) {
            System.out.println("Error during bank operation");
        }
    }
}
