import java.util.Scanner;
public class ComparisonProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Input
        System.out.print("Enter first number: ");
        int num1 = input.nextInt();
        System.out.print("Enter second number: ");
        int num2 = input.nextInt();
        // Comparisons
        System.out.println("First > Second: " + (num1 > num2));
        System.out.println("First < Second: " + (num1 < num2));
        System.out.println("First == Second: " + (num1 == num2));
        // Logical
        System.out.println("Both even: " + (num1 % 2 == 0 && num2 % 2 == 0));
        System.out.println("At least one positive: " + (num1 > 0 || num2 > 0));    
    }

}