import java.util.Scanner;

public class PalindromeChecker {

    /**
     * Checks if a number is a palindrome
     * A palindrome number reads the same forwards and backwards
     * 
     * @param number the number to check
     * @return true if the number is a palindrome, false otherwise
     */
    public static boolean isPalindrome(int number) {
        // Handle negative numbers - they are not palindromes
        if (number < 0) {
            return false;
        }

        // Get the original number to compare later
        int original = number;
        int reversed = 0;

        // Reverse the number
        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return original == reversed;
    }

    /**
     * Alternative method using String approach
     */
    public static boolean isPalindromeString(int number) {
        if (number < 0) {
            return false;
        }

        String numStr = String.valueOf(number);
        String reversed = new StringBuilder(numStr).reverse().toString();
        return numStr.equals(reversed);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueChecking = true;

        System.out.println("Palindrome Number Checker");
        System.out.println("========================\n");

        while (continueChecking) {
            System.out.print("Enter a number to check (or 'exit' to quit): ");

            try {
                String input = scanner.nextLine().trim();

                // Check if user wants to exit
                if (input.equalsIgnoreCase("exit")) {
                    continueChecking = false;
                    System.out.println("\nThank you for using Palindrome Number Checker!");
                    break;
                }

                // Parse the input to an integer
                int number = Integer.parseInt(input);
                boolean result = isPalindrome(number);
                System.out.println(number + " is " + (result ? "a" : "not a") + " palindrome\n");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid integer.\n");
            }
        }

        scanner.close();
    }
}