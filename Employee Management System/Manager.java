public class Manager extends Employee {
    public Manager(String name, int id, double salary) {
        super(name, id, salary);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Manager - Manages teams and projects.");
    }

    @Override
    public void payTax() {
        System.out.println("Manager pays 25% tax.");
    }

    public void approveLeave() {
        System.out.println("Manager approves leave.");
    }
}
