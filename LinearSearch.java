import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        int[] data = {23, 45, 12, 67, 34, 89, 56, 78, 90, 33};
        Scanner input = new Scanner(System.in);
        System.out.print("Enter search key: ");
        int key = input.nextInt();
        int comparisons = 0;
        int foundIndex = -1;
        for (int i = 0; i < data.length; i++) {
            comparisons++;
            if (data[i] == key) {
                foundIndex = i;
                break; // Stop searching once found
            }
        }
        if (foundIndex != -1) {
            System.out.println("Element found at index: " + foundIndex);
        } else {
            System.out.println("Element not found");
        }
        System.out.println("Total comparisons made: " + comparisons);
    }
}