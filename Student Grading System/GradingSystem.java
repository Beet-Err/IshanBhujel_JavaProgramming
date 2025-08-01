import java.util.Scanner;

public class GradingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student student = new Student();

        try {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            String marks = sc.nextLine();

            student.setDetails(name, marks);
            student.displayResult();

        } catch (InvalidMarkException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Grading process completed.");
            sc.close();
        }
    }
}
