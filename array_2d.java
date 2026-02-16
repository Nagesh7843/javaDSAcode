
public class array_2d {

    public static void main(String[] args) {

        int matrix[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        // int arr[][] = {
        //     {1, 2, 3},
        //     {4, 5, 6},
        //     {7, 8, 9}
        // };
        // print2d(arr);
        // for (int[] row : arr) {
        //     for (int element : row) {
        //         System.out.print(element + " ");
        //     }
        //     System.out.println();
        // }

        // demonstrate the arr2d method
        // arr2d();
        arr_2d();
        strsearch(matrix, 8);
        printnumber();
        addition();
        transpose();
    }

    // public static void print2d(int[][] arr) {
    //     for (int[] row : arr) {
    //         for (int element : row) {
    //             System.out.print(element + " ");
    //         }
    //         System.out.println();
    //     }
    // }
    public static void arr_2d() {
        int matrix[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        for (int i = 0; i < matrix.length; i++) {
            for (int j = matrix[i].length - 1; j >= 0; j--) {
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }

    }

    public static void strsearch(int matrix[][], int key) {
        int row = 0, col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == key) {
                System.out.println("KEY is found at " + row + ", " + col);
                return;
            } else if (key < matrix[row][col]) {
                col--;
            } else {
                row++;
            }
        }
        System.out.println("Key not found");
    }

    public static void printnumber() {
        int matrix[][] = {{1, 7, 3}, {4, 5, 6}, {7, 7, 9}};
        int num = 7, key = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == num) {
                    key++;
                }
            }
        }
        System.out.println("The number 7 in the matrix is " + key + " times ");
    }

    public static void addition() {
        int[][] nums = {{1, 4, 9}, {11, 4, 3}, {2, 2, 3}};
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                // Sum all elements in the second row and second column (intersection counted twice)
                if (i == 1) {
                    sum += nums[i][j];
                }
            }
        }
        System.out.println("The sum of the element in the second row is " + sum);
    }

    public static void transpose() {
        int matrix[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int transpose[][] = new int[matrix[0].length][matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
}
//     public static void arr2d() {
//         int matrix[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//         for (int[] row : matrix) {
//             for (int element : row) {
//                 System.out.print(element + " ");
//             }
//             System.out.println();
//         }
//     }
// }
