import java.util.Scanner;
import java.util.Stack;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Stack<Character> stack = new Stack<>();

        System.out.println("=== Palindrome Checker App - UC5 ===");
        System.out.print("Enter a string: ");
        String inputString = scanner.nextLine();

        // Step 1: Push characters into stack
        for (int i = 0; i < inputString.length(); i++) {
            stack.push(inputString.charAt(i));
        }

        // Step 2: Pop characters and compare
        boolean isPalindrome = true;

        for (int i = 0; i < inputString.length(); i++) {
            char poppedChar = stack.pop();

            if (inputString.charAt(i) != poppedChar) {
                isPalindrome = false;
                break;
            }
        }

        // Step 3: Print result
        if (isPalindrome) {
            System.out.println("Result: The given string is a Palindrome.");
        } else {
            System.out.println("Result: The given string is NOT a Palindrome.");
        }

        scanner.close();
    }
}
