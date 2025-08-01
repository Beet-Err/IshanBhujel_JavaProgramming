public class BankingSystem {
    public static void main(String[] args) {
        Bank bank = new Bank("Global Trust Bank");
        bank.displayBank();

        Account acc1 = new Account(101, 1000.00, "Prajjwol Bhandari", "Kathmandu, Nepal");
        acc1.displayAccountDetails();


        acc1 = null;
        System.gc();
    }
}
