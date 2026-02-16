
import java.util.*;

public class input_in_java {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.next();//next function only capture or print upto the space between the two words
            System.out.println(input);

            sc.nextLine(); // consume the newline left by next()
            String name = sc.nextLine();//this print the whole sentence with space between them 
            System.out.println(name);

            Float name1 = sc.nextFloat();
            System.out.println(name1);
        }


        /*next 
 * nextLine
 * nextInt
 * nextByte
 * nextFloat
 * nextDouble
 * nextShort
 * nextLong
         */
    }
}
