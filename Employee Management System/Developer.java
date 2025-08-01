public class Developer extends Employee {
    public Developer(String name, int id, double salary) {
        super(name, id, salary);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Developer - Writes and maintains code.");
    }

    @Override
    public void payTax() {
        System.out.println("Developer pays 20% tax.");
    }

    public void writeCode() {
        System.out.println("Developer is coding...");
    }
}
