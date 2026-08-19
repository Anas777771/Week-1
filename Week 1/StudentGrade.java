import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter mark (0 - 100): ");
        double mark = scanner.nextDouble();

        char grade;

        if (mark >= 80 && mark <= 100) {
            grade = 'A';
        } else if (mark >= 65) {
            grade = 'B';
        } else if (mark >= 50) {
            grade = 'C';
        } else if (mark >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("\n--- Student Result ---");
        System.out.println("Name: " + studentName);
        System.out.println("Mark: " + mark);
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}