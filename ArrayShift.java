import java.util.Scanner;
import java.util.Arrays;
public class ArrayShift {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] original = new int[6];
        System.out.println("Enter 6 integers:");
        for (int i = 0; i < 6; i++) original[i] = input.nextInt();       
        System.out.println("Original: " + Arrays.toString(original));
        // Right Shift (1 position)
        int[] rightShift = new int[6];
        rightShift[0] = original[5]; // Last moves to front
        for (int i = 0; i < 5; i++) rightShift[i + 1] = original[i];
        System.out.println("Right shift: " + Arrays.toString(rightShift));
        // Left Rotate (2 positions)
        int[] leftRotate = new int[6];
        for (int i = 0; i < 6; i++) {
            // Formula: (current index + (length - rotation)) % length
            leftRotate[i] = original[(i + 2) % 6];
        }
        System.out.println("Left rotate by 2: " + Arrays.toString(leftRotate));
    }
}