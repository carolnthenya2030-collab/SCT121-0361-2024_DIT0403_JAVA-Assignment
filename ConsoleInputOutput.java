import java.util.Scanner;
public class ConsoleInputOutput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Input
        System.out.print("Enter your full name: ");
        String name = input.nextLine();
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.print("Enter your height in meters: ");
        double height = input.nextDouble();
        // Output
        System.out.println("=== CONSOLE OUTPUT ===");
        System.out.println("Welcome " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " meters");
    }
}