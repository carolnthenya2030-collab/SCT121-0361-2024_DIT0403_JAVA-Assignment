import javax.swing.JOptionPane;
public class WrapperExample {
    public static void main(String[] args) {
        // Input as String
        String num1Str = JOptionPane.showInputDialog("Enter first number:");
        String num2Str = JOptionPane.showInputDialog("Enter second number:");
        // Convert to int
        int num1 = Integer.parseInt(num1Str);
        int num2 = Integer.parseInt(num2Str);
        // Calculations
        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        int quotient = num1 / num2;
        // Output
        JOptionPane.showMessageDialog(null,
                "Sum: " + sum +
                "\nDifference: " + difference +
                "\nProduct: " + product +
                "\nQuotient: " + quotient);
    }
}