import java.util.Scanner;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Palindrome Checker App - UC10 ===");
        System.out.print("Enter a string: ");
        String inputString = scanner.nextLine();

        // Step 1: Normalize string
        // Remove all spaces and convert to lowercase
        String normalizedString = inputString.replaceAll("\\s+", "").toLowerCase();

        // Step 2: Apply palindrome logic (Two-pointer approach)
        boolean isPalindrome = true;
        int start = 0;
        int end = normalizedString.length() - 1;

        while (start < end) {
            if (normalizedString.charAt(start) != normalizedString.charAt(end)) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Step 3: Display result
        if (isPalindrome) {
            System.out.println("Result: The given string is a Palindrome (ignoring spaces and case).");
        } else {
            System.out.println("Result: The given string is NOT a Palindrome.");
        }

        scanner.close();
    }
}
