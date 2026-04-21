import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student's marks (0-100): ");
        int marks = scanner.nextInt();
        // Check for invalid marks first
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Please enter a value between 0 and 100.");
        } else if (marks >= 70) {
            System.out.println("Grade: A - Remark: Excellent");
        } else if (marks >= 60) {
            System.out.println("Grade: B - Remark: Very Good");
        } else if (marks >= 50) {
            System.out.println("Grade: C - Remark: Good");
        } else if (marks >= 40) {
            System.out.println("Grade: D - Remark: Pass");
        } else {
            System.out.println("Grade: E - Remark: Fail");
            }
        scanner.close();
    }
}