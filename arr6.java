import java.util.Scanner;

public class arr6 {

    static int[] prefixSum(int[] arr) {
        int[] ans = new int[arr.length];
        ans[0] = arr[0];
        for (int i = 1; i < ans.length; i++) {
            ans[i] = ans[i - 1] + arr[i];
        }
        return ans;
    }

    static int[] prefixSumSameArr(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            arr[i] += arr[i - 1];
        }
        return arr;
    }

    static void takeInput1Based(int[] arr){
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    static void suffixSum(int[] arr){
        for (int i = arr.length-2; i >= 0; i--) {
            arr[i] += arr[i+1];
        }
    }

    static int arraySum(int[] arr){
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
        return total;
    }

    static boolean equalSumPartition(int[] arr){
        int total = arraySum(arr);
        int prefix = 0;
        int suffix = 0;
        for (int i = 0; i < arr.length; i++) {
            prefix += arr[i];
            suffix = total - prefix;
            if (prefix == suffix) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        // // Problem 1
        // // Prefix Sum
        // int[] array1 = new int[n];
        // arr2.take_input(array1);
        // int[] ans = prefixSum(array1);
        // arr2.print_array(ans);

        // // Problem 2
        // // Prefix sum same array
        // int array2[] = new int[n];
        // arr2.take_input(array2);
        // int[] ans = prefixSumSameArr(array2);
        // arr2.print_array(ans);

        // // Problem 3
        // // sum of the range from i to r in a array
        // int[] array3 = new int[n+1];
        // takeInput1Based(array3);
        // int[] ans = prefixSumSameArr(array3);
        // System.out.println("Enter the number of queries");
        // int q = sc.nextInt();
        // while (q > 0) {
        //     System.out.println("Enter the values of l and r");
        //     int l = sc.nextInt();
        //     int r = sc.nextInt();
        //     int answer = ans[r] - ans[l-1];
        //     System.out.println(answer);
        //     q--;
        // }

        // Problem 4 
        // Divide the array into subarrays of equal sum(use prefix sum and suffix sum)
        int[] array4 = new int[n];
        arr2.take_input(array4);
        boolean ans = equalSumPartition(array4);
        System.out.println(ans);
        // if (ans == true) {
        //     System.out.println("True");
        // }
        // else{
        //     System.out.println("False");
        // }
    }
}