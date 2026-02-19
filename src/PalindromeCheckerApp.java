import java.util.Scanner;
import java.util.Deque;
import java.util.LinkedList;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Deque<Character> deque = new LinkedList<>();

        System.out.println("=== Palindrome Checker App - UC7 ===");
        System.out.print("Enter a string: ");
        String inputString = scanner.nextLine();

        // Step 1: Insert characters into deque
        for (int i = 0; i < inputString.length(); i++) {
            deque.addLast(inputString.charAt(i));
        }

        // Step 2: Compare front and rear elements
        boolean isPalindrome = true;

        while (deque.size() > 1) {

            char frontChar = deque.removeFirst();
            char rearChar = deque.removeLast();

            if (frontChar != rearChar) {
                isPalindrome = false;
                break;
            }
        }

        // Step 3: Display result
        if (isPalindrome) {
            System.out.println("Result: The given string is a Palindrome.");
        } else {
            System.out.println("Result: The given string is NOT a Palindrome.");
        }

        scanner.close();
    }
}
