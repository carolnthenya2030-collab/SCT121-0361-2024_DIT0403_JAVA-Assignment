 import java.util.Scanner;
public class StudentMarks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] marks = new double[8];
        double sum = 0;
        int passed = 0, failed = 0;
        // Input marks
        for (int i = 0; i < 8; i++) {
            System.out.print("Enter mark for student " + (i + 1) + ": ");
            marks[i] = input.nextDouble();
            sum += marks[i]; 
            if (marks[i] >= 50) passed++;
            else failed++;
        }
        // Calculations
        double highest = marks[0], lowest = marks[0];
        for (double m : marks) {
            if (m > highest) highest = m;
            if (m < lowest) lowest = m;
        }
        // Displays
        System.out.println("\n--- Results ---");
        System.out.println("Highest mark: " + highest);
        System.out.println("Lowest mark: " + lowest);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (sum / 8));
        System.out.println("Students Passed: " + passed);
        System.out.println("Students Failed: " + failed);
        System.out.print("Reverse Order: ");
        for (int i = 7; i >= 0; i--) {
            System.out.print(marks[i] + " ");
        }
    }
}