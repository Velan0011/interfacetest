package interfacetest;
import java.util.Scanner;

public class StringMethodsDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        String str = sc.nextLine();

        String upper = str.toUpperCase();
        String lower = str.toLowerCase();
        int length = str.length();
        String reversed = new StringBuilder(str).reverse().toString();

        boolean isPalindrome = str.equalsIgnoreCase(reversed);

        int vowels = 0;
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            }
        }

        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
        System.out.println("Length: " + length);
        System.out.println("Reverse: " + reversed);
        System.out.println("Palindrome: " + (isPalindrome ? "Yes" : "No"));
        System.out.println("Vowels: " + vowels);

        sc.close();
    }
}