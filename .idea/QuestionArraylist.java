
import java.util.ArrayList;

public class QuestionArraylist {

    public static Boolean monotonic(ArrayList<Integer> list) {

        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(1 + i) < list.get(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(4);
        list.add(4);
        System.out.println(monotonic(list));
    }
}
