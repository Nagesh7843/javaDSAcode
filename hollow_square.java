
public class hollow_square {

    public static void main(String[] args) {

        int n = 4, m = 5;
        for (int j = 1; j <= 4; j++) {
            for (int i = 1; i <= 5; i++) {
                if (i == 1 || j == 1 || i == m || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.print("\n");
        }
    }

}
