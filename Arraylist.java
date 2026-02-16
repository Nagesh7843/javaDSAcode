
import java.util.*;

public class Arraylist {

    public static void main(String[] args) {
        //Syntax of the Arraylist 
        ArrayList<Integer> list = new ArrayList<>();

        //Operaion on the ArrayList in the java 
        //Add operation on the Arraylist
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);
        list.add(1, 9);
        System.out.println(list);

        // //Get operation on Arraylist
        // int element = list.get(2);
        // System.out.println(element);
        // //Delete operation on the Arraylist
        // list.remove(2);
        // System.out.println(list);
        // //set element at index
        // list.set(2, 10);
        // System.out.println(list);
        // //Contains operatioon
        // System.out.println(list.contains(1));
        // System.out.println(list.contains(3));
        //For iteration we use the size(), get() function in the java 
        // System.out.println(list.size());
        //Print the Arraylist
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + "");
        }

        System.out.println();
        //Reverse the array in the arraylist
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i));
        }

        System.out.println();
        //Find max in the Arraylist
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < list.size(); i++) {
            if (max < list.get(i)) {
                max = list.get(i);
            }
        }
        System.out.print(max);

        // Sorting method in the Arraylist 
        ArrayList<Integer> list1 = new ArrayList<>();

        list1.add(3);
        list1.add(1);
        list1.add(7);
        list1.add(9);
        list1.add(0);
        list1.add(6);

        System.out.println(list1);
        Collections.sort(list1);
        System.out.println(list1);
        Collections.sort(list1, Collections.reverseOrder());
        System.out.println(list1);

    }
}
