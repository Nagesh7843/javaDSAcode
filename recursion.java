
class recursion {

    public static void printno(int no) {
        if (no == 10) {
            System.out.println(no);
            return;
        }
        System.out.println(no + " ");
        printno(no + 1);
    }

    public static int fact(int n) {
        if (n == 0) {
            return 1;
        }
        int factn = n * fact(n - 1);
        System.out.println(factn);
        return factn;
    }

    public static int sumfn(int o) {
        if (o == 0) {
            return 1;
        }
        return o + sumfn(o - 1);
    }

    public static int fib(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }

    public static int firstoccurance(int[] arr, int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return firstoccurance(arr, key, i + 1);
    }

    public static int lastoccurance(int[] arr, int key, int i) {
        if (i <= 0) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return lastoccurance(arr, key, i - 1);
    }

    public static int power(int x, int y) {
        if (y == 1) {
            return x;
        }
        return x * power(x, y - 1);
    }

    public static void main(String[] args) {
        // printno(1);
        // fact(5);
        // System.out.println(sumfn(10));
        // System.out.println(fib(25));
        // int[] arr = {10, 6, 3, 4, 5, 6, 7, 8,};
        // int i = arr.length - 1;
        // System.out.println(firstoccurance(arr, 7, 0));
        // System.out.println(lastoccurance(arr, 6, i));
        System.out.println(power(10, 2));

    }
}
