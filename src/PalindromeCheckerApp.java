// File: PalindromeCheckerApp.java

public class PalindromeCheckerApp {

    static final String APP_VERSION = "1.0";

    public static void main(String[] args) {
        // Welcome message (from UC1)
        System.out.println("*************************************");
        System.out.println(" Welcome to the Palindrome Checker App ");
        System.out.println("*************************************");
        System.out.println("Application Version: " + APP_VERSION);
        System.out.println();

        // UC2: Hardcoded palindrome check
        String word = "madam";
        String reversed = new StringBuilder(word).reverse().toString();

        if (word.equals(reversed)) {
            System.out.println("\"" + word + "\" is a palindrome!");
        } else {
            System.out.println("\"" + word + "\" is NOT a palindrome.");
        }
    }
}
