
public class duplicateelement {

    public static void main(String[] args) {
        int[] arr = {9, 1, 3, 4, 2, 1, 7, 8};

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                }
            }
        }
    }
}
