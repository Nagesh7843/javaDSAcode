
public class distructure {

//to find the notes in the given amount 
    public static void main(String[] args) {
        int number = 60;
        int n1;
        int count = 0;

        if (number >= 100) {
            n1 = number / 100;
            count += n1;
            number = number % 100;
        }
        if (number >= 50) {
            n1 = number / 50;
            count += n1;
            number = number % 50;
        }
        if (number >= 10) {
            n1 = number / 10;
            count += n1;
            number = number % 10;
        }
        if (number >= 5) {
            n1 = number / 5;
            count += n1;
            number = number % 5;
        }
        if (number > 1) {
            n1 = number / 1;
            count += n1;
            number = number % 1;
        }

        System.out.println(count);
    }
}
