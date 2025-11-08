import java.util.Scanner;

public class arr4 {
    static void swap(int a,int b){
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("a: " + a + " b: " + b);
    }

    static void reverseArray(int arr[],int n){
        int [] arrl = new int[n];
        int j = 0;
        for (int i = arr.length-1; i >= 0; i--) {
            arrl[j++] = arr[i];
        }
        for (int i = 0; i < arrl.length; i++) {
            System.out.print(arrl[i]+" ");
        }
    }

    static void swapInPlace(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        
    }

    static void reverseArrayInPlace(int[] arr){
        int i = 0;
        int j = arr.length-1;
        while(i<j){
            swapInPlace(arr,i,j);
            i++;
            j--;
        }
        for (int k = 0; k < arr.length; k++) {
            System.out.print(arr[k]+" ");
        }
    }

    static int[] rotate(int[] arr,int k){
        int n = arr.length;
        k = k % n;
        int j = 0;
        int[] ans = new int[n];
        for(int i = n-k;i<n;i++){
            ans[j++] = arr[i];
        }
        for (int l = 0; l < n-k; l++) {
            ans[j++] = arr[l];
        }
        return ans;
    }

    static void reverseArrayInPlaceForRotation(int[] arr,int i,int j){
        while(i<j){
            swapInPlace(arr,i,j);
            i++;
            j--;
        }
    }

    static void rotateInPlace(int[] arr,int k){
        int n = arr.length-1;
        k = k%n;
        int p = n-k;
        reverseArrayInPlaceForRotation(arr, 0, p);
        reverseArrayInPlaceForRotation(arr, p+1, n);
        reverseArrayInPlaceForRotation(arr, 0, n);

        System.out.println("Rotated Array is:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }

    static void freqArray(int arr[],int q){
        Scanner sc = new Scanner(System.in);

        int[] freq = new int[100005];

        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }
        while (q>0) {
            System.out.println("Enter the number to be searched");
            int x = sc.nextInt();
            if (freq[x]>0) {
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
            q--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        // int a = 4;
        // int b = 9;
        // System.out.println("Before Swap");
        // System.out.println("a: " + a + " b: " + b);
        // System.out.println("After Swap");
        // swap(a, b);

        // // Problem 1
        // // Reversing an array
        // int[] array1 = new int[n];
        // arr2.take_input(array1);
        // reverseArray(array1,n);
        
        // // Problem 2
        // // Reverse Array in place
        // int array2[] = new int[n];
        // arr2.take_input(array2);
        // reverseArrayInPlace(array2);

        // // Problem 3
        // // Rotate the given array 'a' by K given steps,where k is non-negative.K can be greatrer than n
        // int array3[] = new int[n];
        // arr2.take_input(array3);
        // System.out.println("Enter the number of times you want to rotate the array");
        // int k = sc.nextInt();
        // arr2.print_array(rotate(array3, k)); 
        
        // // problem 4
        // // Rotate the array by K given steps without using additional array
        // int array4[] = new int[n];
        // arr2.take_input(array4);
        // System.out.println("Enter the value of K");
        // int k = sc.nextInt();
        // rotateInPlace(array4, k);

        // // problem 5
        // // Check wheather the Q number of elements are present in the array using frequency array
        // int[] array5 = new int[n];
        // arr2.take_input(array5);
        // System.out.println("Enter the number of Queries");
        // int q = sc.nextInt();
        // freqArray(array5,q);
    }
}
