
public class array_in_java {

    public static void marks_fun(int marks[], int unchangable) {
        //cll by reference or cll br value 
        //arry is cll by referenc type or the variables is call by value
        unchangable = 10;
        for (int i = 0; i < marks.length; i++) {
            marks[i] = marks[i] + 1;

        }
    }

    public static int linear_search(int number[], int key) {
        //find index of an arry 
        for (int i = 0; i <= number.length; i++) {
            if (number[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int find_no(int number[]) {
        //print the smallest and largest number in the array 
        int lsrgest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for (int i = 0; i < number.length; i++) {
            if (lsrgest < number[i]) {
                lsrgest = number[i];
                if (smallest > number[i]) {
                    smallest = number[i];
                }

            }
        }
        System.out.println(smallest);

        return lsrgest;

    }

    //reverse an array 
    public static int reverse_arry(int[] number) {
        int first = 0;
        int last = number.length - 1;
        while (first < last) {
            int temp = number[last];
            number[last] = number[first];
            number[first] = temp;

            first++;
            last--;
        }
        return last;

    }

    //print pairs in aaray
    public static void pairs_in_arry(int[] number) {

        for (int i = 0; i <= number.length; i++) {
            int current = number[i];
            for (int j = i + 1; j < number.length; j++) {
                System.out.print("(" + current + "," + number[j] + ") ");

            }
            System.out.println();
        }
    }

    //print subarray of array 
    public static void subarrys(int number[]) {

        for (int i = 0; i <= number.length; i++) {
            for (int j = i; j <= number.length; j++) {
                for (int k = i; k < j; k++) {
                    System.out.print(number[k] + " ");

                }
                System.err.println("");

            }
            System.err.println("");
        }

    }

    //sum of a subarray of array //brute force
    public static void sum(int number[]) {

        for (int i = 0; i <= number.length; i++) {
            for (int j = i; j <= number.length; j++) {
                int sum = 0;
                for (int k = i; k < j; k++) {
                    System.out.print(number[k] + " ");
                    sum += number[k];
                }
                System.err.println(" sum is " + sum + number[j - 1]);

            }
            System.err.println("");
        }

    }

    //kadanes principle to find sum of sub array 
    public static void kadanas(int number[]) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for (int i = 0; i < number.length; i++) {
            cs = cs + number[i];
            if (cs < 0) {
                cs = 0;
            }
            ms = Math.max(cs, ms);
        }
        System.out.println("our max subarray sum is :" + ms);
    }

    // rain water trapped to find rain water trapped in the two walls 
    public static int trap(int h[]) {
        int n = h.length, l = 0, r = n - 1;
        int leftMax = 0, rightMax = 0, water = 0;

        while (l < r) {
            if (h[l] <= h[r]) { // process left side
                leftMax = Math.max(leftMax, h[l]);
                water += leftMax - h[l];
                l++;
            } else {            // process right side
                rightMax = Math.max(rightMax, h[r]);
                water += rightMax - h[r];
                r--;
            }
        }

        return water;
    }

    //when to buy or when to sell
    public static int stock(int prices[]) {
        int buyprice = Integer.MAX_VALUE;
        int maxvalue = 0;

        for (int i = 0; i < prices.length; i++) {
            if (buyprice < prices[i]) {
                int profit = prices[i] - buyprice;
                maxvalue = Math.max(maxvalue, profit);
            } else {
                buyprice = prices[i];
            }
        }
        return maxvalue;
    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // String marks[] = new String[50];
        // System.out.print("Enter the value:");
        // int marks[] = {12, 34, 56};
        // int unchangable = 5;

        // // marks[0] = sc.nextInt();
        // marks_fun(marks, unchangable);
        // System.out.println(unchangable);
        // for (int i = 0; i <= marks.length; i++) {
        //     System.out.println(marks[i]);
        // }
        // int number[] = {2, 56, 78, 8, 98, 5, 7, 8, 34};
        // int key = 34;
        // int index = linear_search(number, key);
        // if (index == -1) {
        //     System.out.print("404 NOT FOUND");
        // } else {
        //     System.out.print("The Index is :" + index);
        // }
        // int arr[] = {2, 3, 4, 6, 8, 9, 7};
        // System.out.print(find_no(arr));
        // int number[] = {2, 3, 4, 6, 8, 9, 7};
        // reverse_arry(number);
        // for (int i = 0; i < number.length; i++) {
        //     System.out.print(number[i]);
        // }
        // int number[] = {1, 23, 4, 5, 6, 78, 9};
        // pairs_in_arry(number);
        // int number[] = {1, 23, 4, 5, 6, 78, 9};
        // subarrys(number);
        // int number[] = {1, 23, 4, 5, 6, 78, 9};
        // sum(number);
        // int number[] = {1, -23, 4, -5, 6, -78, 9};
        // kadanas(number);
        // int h[] = {23, 4, 5, 6, 78, 9};
        // System.out.println(trap(h));
        int prices[] = {23, 4, 5, 6, 78, 9};
        System.out.print(stock(prices));
    }

}
