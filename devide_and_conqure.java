
public class devide_and_conqure {

    public static int search(int arr[], int tar, int si, int ei) {

        if (si > ei) {
            return -1;
        }

        int mid = si + (ei - si) / 2;

        if (arr[mid] == tar) {
            return mid;
        }//if the target is the mid 

        // line 1
        if (arr[si] <= arr[mid]) {

            // for the left part of the array 
            if (arr[si] <= tar && tar <= arr[mid]) {
                return search(arr, tar, si, mid - 1);
            } //for the right part of the array  
            else {
                return search(arr, tar, mid + 1, ei);
            }
        } //line 2 
        else {
            //for the right part of the array 
            if (arr[mid] <= tar && tar <= arr[ei]) {
                return search(arr, tar, mid + 1, ei);
            } //for the left part of the array  
            else {
                return search(arr, tar, si, mid - 1);
            }
        }

    }

    public static void main(String[] args) {
        int arr[] = {4, 5, 6, 7, 0, 1, 2, 3};
        int target = 0;
        int trid = search(arr, target, 0, arr.length - 1);
        System.out.println(trid);
    }
}
