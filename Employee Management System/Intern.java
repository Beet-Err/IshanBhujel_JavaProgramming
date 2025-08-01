public class Intern extends Employee {
    public Intern(String name, int id, double salary) {
        super(name, id, salary);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Intern - Assists and learns.");
    }

    @Override
    public void payTax() {
        System.out.println("Intern pays 5% tax.");
    }

    public void attendTraining() {
        System.out.println("Intern is attending training.");
    }
}
