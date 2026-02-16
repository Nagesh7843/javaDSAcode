
import java.util.Scanner;

public class halfpyramid {

    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Take string input and check palindrome
        stringInput();

        // Show string builder demo
        stringBuilder();

        touppercase(("hi my name is nagesh "));
    }

    public static void stringInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String hello = sc.nextLine();
        System.out.println("You entered: " + hello);

        boolean isPalindrome = palindrome(hello);
        System.out.println("Is palindrome: " + isPalindrome);
    }

    public static boolean palindrome(String hi) {
        int n = hi.length();
        for (int i = 0; i < n / 2; i++) {
            if (hi.charAt(i) != hi.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static void stringBuilder() {
        StringBuilder sb = new StringBuilder();
        for (char i = 'a'; i <= 'z'; i++) {
            sb.append(" " + i);
        }
        System.out.println("Alphabet sequence: " + sb);
    }

    public static void touppercase(String str) {
        StringBuilder sb = new StringBuilder();

        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for (int i = 1; i < str.length(); i++) {
            ch = str.charAt(i);
            if (str.charAt(i) == ' ' && i < str.length() - 1) {
                sb.append(ch);
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(ch);
            }
        }
        System.out.println(sb);
    }
}
