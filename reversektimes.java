
import java.util.Arrays;

public class reversektimes {

    public static void main(String[] args) {
        int arr[] = {1, 3, 4, 5, 6};
        int k = 5;

        int[] result = reversektime(arr, k);

        System.out.println(Arrays.toString(result));
    }

    public static int[] reversektime(int[] arr, int k) {

        if (k % 2 == 0) {
            return arr.clone();
        }

        int[] result = arr.clone();
        int i = 0, j = result.length - 1;
        while (i < j) {
            int temp = result[i];
            result[i] = result[j];
            result[j] = temp;
            i++;
            j--;
        }

        return result;
    }
}
