public class EvenNumbers {
    public static void main(String[] args) {
        int sum = 0;
        int count = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) { // Check if the number is even
                sum += i;
                count++;
            }
        }
        double average = (double) sum / count;
        System.out.println("Sum of even numbers: " + sum);
        System.out.println("Count of even numbers: " + count);
        System.out.println("Average of even numbers: " + average);
    }
}