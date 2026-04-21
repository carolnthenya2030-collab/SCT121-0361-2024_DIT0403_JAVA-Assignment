import java.util.Scanner;
public class ModulusProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Input
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        // Even or odd
        if (num % 2 == 0) {
            System.out.println("Number is Even");
        } else {
            System.out.println("Number is Odd");
        }
        // Divisible by 5
        if (num % 5 == 0) {
            System.out.println("Divisible by 5");
        } else {
            System.out.println("Not divisible by 5");
        }
        // Remainder when divided by 3
        System.out.println("Remainder when divided by 3: " + (num % 3));
    }
}