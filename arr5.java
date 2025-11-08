import java.util.Scanner;
public class arr5 {

    static void arrayInput(int arr[]){
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    static void printArray(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println("\n");
    }

    static void sortZeroAndOne(int[] arr){
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==0) {
            count++;
            }
        }
        for (int i = 0; i < count-1; i++) {
        arr[i] = 0;
        }
        for (int i = count; i < arr.length; i++) {
        arr[i] = 1;
        }
        printArray(arr);
    }

    static void swapArray(int[] arr,int i ,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void optimizedZeroAndOne(int[] arr){
        int i = 0;
        int j = arr.length - 1;
        while (i<j) {
            if (arr[i]>arr[j]) {
                swapArray(arr, i, j);
            }
            i++;
            j--;
        }
        printArray(arr);
    }

    static void evenOddSort(int[] arr){
        int i = 0;
        int j = arr.length-1;
        while (i<j) {
            if (arr[i]% 2 != 0 && arr[j]% 2 == 0) {
                swapArray(arr, i, j);
                i++;
                j--;
            }
            if (arr[i]%2==0) {
                i++;
            }
            if (arr[j]%2!=0) {
                j--;
            }
        }
        printArray(arr);
    }

    static void nonDecSqSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i]*arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i]>arr[j]) {
                    swapArray(arr, i, j);
                }
            }
        }
        printArray(arr);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();

        // // Problem 1
        // // Sort an Array containing 0,1
        // int[] array1 = new int[n];
        // arrayInput(array1);
        // // sortZeroAndOne(array1);
        // optimizedZeroAndOne(array1);

        // // Problem 2
        // // Sort an array with all the even numbers at the begining and odd numbers at the end
        // int[] array2 = new int[n];
        // arrayInput(array2);
        // evenOddSort(array2);

        // // Problem 3
        // // Take an non decreasing array as input and return the squares of each number in same order
        // int[] array3 = new int[n];
        // arrayInput(array3);
        // nonDecSqSort(array3);

    }
}
