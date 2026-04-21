import java.util.Scanner;
public class TaxCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter gender (M/F): ");
        char gender = scanner.next().toUpperCase().charAt(0);
        System.out.print("Enter monthly salary: ");
        double salary = scanner.nextDouble();
        double taxRate = 0;
        if (gender == 'M') {
            if (salary < 30000) {
                taxRate = 0.10; // 10%
            } else {
                taxRate = 0.15; // 15%
            }
        } else if (gender == 'F') {
            if (salary < 25000) {
                taxRate = 0.08; // 8%
            } else {
                taxRate = 0.12; // 12%
            }
        } else {
            System.out.println("Invalid gender input.");
            return;
        }
        double taxAmount = salary * taxRate;
        double netSalary = salary - taxAmount;
        System.out.println("\n--- Tax Details ---");
        System.out.println("Gender: " + (gender == 'M' ? "Male" : "Female"));
        System.out.println("Monthly Salary: " + salary);
        System.out.println("Tax Amount: " + taxAmount);
        System.out.println("Net Salary: " + netSalary);
        scanner.close();
    }
}