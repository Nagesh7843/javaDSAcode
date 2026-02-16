
import java.util.Scanner;

public class functions_in_java {

    public static void function(int a, int b, int c) {
        int t = (a + b + c) / 3;
        System.out.print(t + "\n");

    }

    public static boolean isEven(int a) {
        return a % 2 == 0;
    }

    public static int reverse(int n) {
        int rev = 0;
        int t = n;
        while (n > 0) {
            int lastdigit = n % 10;
            rev = (rev * 10) + lastdigit;
            n = n / 10;
        }
        System.out.print(rev);
        System.out.println();

        if (t == rev) {
            System.out.println("The number is pallindrome:");
        } else {
            System.out.println("The number is not pallindrome:");
        }
        return 0;
    }

    public static void butterfly(int n) {
        int m = n;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

            }
            System.out.println();

        }
        for (int i = m; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

            }
            System.out.println();
        }

    }

    public static void solid_rhombous(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();

        }

    }

    public static void hollow_rectangle(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }

    }

    public static void dimond(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");

            }
            System.out.println();
        }

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");

            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");

            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            // while (true) {
            System.out.print("Enter the first number:");
            int x = sc.nextInt();
            // System.out.print("Enter the second number:");
            // int y = sc.nextInt();
            // System.out.print("Enter the third number:");
            // int z = sc.nextInt();

            //function(x, y, z);
            //System.out.println(isEven(x));
            // reverse(x);
            // butterfly(x);
            // solid_rhombous(x);
            // hollow_rectangle(x);
            dimond(x);

            // }
        }
    }
}
