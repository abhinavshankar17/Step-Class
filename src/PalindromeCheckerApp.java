import java.util.Stack;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        String input = "madamimadam";  // Test string (you can increase size for better benchmarking)

        System.out.println("=== Palindrome Checker App - UC13 (Performance Comparison) ===");
        System.out.println("Input String: " + input);
        System.out.println();

        // Reverse String Approach
        long start1 = System.nanoTime();
        boolean result1 = reverseStringMethod(input);
        long end1 = System.nanoTime();
        long time1 = end1 - start1;

        // Stack Approach
        long start2 = System.nanoTime();
        boolean result2 = stackMethod(input);
        long end2 = System.nanoTime();
        long time2 = end2 - start2;

        // Two Pointer Approach
        long start3 = System.nanoTime();
        boolean result3 = twoPointerMethod(input);
        long end3 = System.nanoTime();
        long time3 = end3 - start3;

        // Display Results
        System.out.println("Reverse String Method Result: " + result1);
        System.out.println("Execution Time: " + time1 + " ns");
        System.out.println();

        System.out.println("Stack Method Result: " + result2);
        System.out.println("Execution Time: " + time2 + " ns");
        System.out.println();

        System.out.println("Two Pointer Method Result: " + result3);
        System.out.println("Execution Time: " + time3 + " ns");
    }

    // Method 1: Reverse String
    public static boolean reverseStringMethod(String input) {

        String reversed = "";

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }

        return input.equals(reversed);
    }

    // Method 2: Stack
    public static boolean stackMethod(String input) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    // Method 3: Two Pointer
    public static boolean twoPointerMethod(String input) {

        int start = 0;
        int end = input.length() - 1;

        while (start < end) {
            if (input.charAt(start) != input.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }
}
