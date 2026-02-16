
import java.util.Scanner;

public class question {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter first no:");
            int a = sc.nextInt();

            System.out.print("Enter first no:");
            int b = sc.nextInt();

            System.out.print("Enter first no:");
            int c = sc.nextInt();

            float s = (a + b + c) / 3f;
            System.out.print(s);
        }
    }
}
