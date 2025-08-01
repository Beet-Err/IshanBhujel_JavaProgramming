public class EmployeeManagementSystem {
    public static void main(String[] args) {
       
        Employee e1 = new Manager("Biraj", 101, 90000);
        Employee e2 = new Developer("Sudip", 102, 70000);
        Employee e3 = new Intern("Prajjwol", 103, 20000);

        
        e1.showDetails();
        e1.displayRole();
        e1.payTax();  
        System.out.println();

        e2.showDetails();
        e2.displayRole();
        e2.payTax();

        System.out.println();

        e3.showDetails();
        e3.displayRole();
        e3.payTax();

        System.out.println("\n--- Downcasting Example ---");
        
        if (e1 instanceof Manager) {
            Manager m = (Manager) e1;
            m.approveLeave();
        }

        if (e2 instanceof Developer) {
            Developer d = (Developer) e2;
            d.writeCode();
        }

        if (e3 instanceof Intern) {
            Intern i = (Intern) e3;
            i.attendTraining();
        }
    }
}
