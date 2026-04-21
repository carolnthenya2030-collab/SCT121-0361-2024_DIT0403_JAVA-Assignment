import java.util.Scanner;
public class GuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Math.random() * 50 gives 0.0 to 49.99; adding 1 and casting to int gives 1 to 50
        int targetNumber = (int)(Math.random() * 50) + 1;
        int guess = 0;
        int attempts = 0;
        System.out.println("Guess a number between 1 and 50!");
        while (guess != targetNumber) {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();
            attempts++;
            if (guess > targetNumber) {
                System.out.println("Too high");
            } else if (guess < targetNumber) {
                System.out.println("Too low");
            }
        }
        System.out.println("Correct! It took you " + attempts + " attempts.");
    }
}