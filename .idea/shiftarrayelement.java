
import java.util.*;

public class shiftarrayelement {

    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);

        int k = 4;
        k %= list.size();

        for (int i = 0; i < k; i++) {
            int element = list.remove(list.size() - 1);
            list.add(0, element);
        }

        System.out.println(list);

        for (int i = 0; i < list.size(); i++) {
            int newelement = list.remove(list.size() - 1);
            list.add(0, newelement);
        }

    }
}
