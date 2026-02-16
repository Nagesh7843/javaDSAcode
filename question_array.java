
public class question_array {

    public static boolean twice(int array[]) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int array[] = {1, 1, 2, 3};
        System.out.println(twice(array));

    }

}
