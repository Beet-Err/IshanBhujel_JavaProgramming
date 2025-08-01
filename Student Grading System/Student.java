public class Student {
    private String name;
    private double marks;

    public void setDetails(String nameInput, String marksInput) throws InvalidMarkException {
        this.name = nameInput.trim().toUpperCase();

        try {
            marks = Double.parseDouble(marksInput);

            if (marks < 0 || marks > 100) {
                throw new InvalidMarkException("Marks must be between 0 and 100.");
            }

        } catch (NumberFormatException e) {
            throw new InvalidMarkException("Invalid number format for marks.");
        }
    }

    public void displayResult() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        if (marks >= 80) {
            System.out.println("Grade: A");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
        } else if (marks >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }
    }
}
