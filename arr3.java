import java.util.Scanner;

public class arr3 {
    static void target_value(int[] arr, int target) {
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    ans++;
                }
            }
        }
        System.out.println("Total number of pairs = " + ans);
    }

    static int targetValueTriplet(int[] arr, int target) {
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        System.out.println(arr[i] + "," + arr[j] + "," + arr[k]);
                        ans++;
                    }
                }
            }
        }
        return ans;
    }

    static int uniqueEle(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    arr[i] = -1;
                    arr[j] = -1;
                }
            }
        }
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != -1) {
                ans = arr[i];
            }
        }
        return ans;
    }

    static void findSecondMaxInt(int arr[]) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == max) {
                arr[i] = Integer.MIN_VALUE;
            }
        }
        int max2 = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max2) {
                max2 = arr[i];
            }
        }
        System.out.println("Second maximum element of the array is: " + max2);
    }

    static void duplicateElement(int arr[]) {
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    ans = arr[i];
                    break;
                }
            }
        }
        System.out.println("First duplicate element of the array is: " + ans);
    }

    static void lastDuplicateElement(int arr[]) {
        int ans = -1;
        for (int i = arr.length - 1; i >= 0; i--) {
            for (int j = i - 1; j >= 0; j--) {
                if (arr[i] == arr[j]) {
                    ans = arr[i];
                    break;
                }
            }
            if (ans != -1) {
                break;
            }
        }
        System.out.println("Last duplicate element of the array is: " + ans);
    }

    static void secondSmallestElement(int arr[]){
        int min = Integer.MAX_VALUE;
        for(int i = 0; i<arr.length; i++){
            if (arr[i]<min) {
                min = arr[i];
            }
        }
        for(int i = 0;i<arr.length;i++){
            if (arr[i] == min) {
                arr[i] = Integer.MAX_VALUE;
            }
        }
        int min2 = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]<min2) {
                min2 = arr[i];
            }
        }
        System.out.println("Second smallest element of the array is "+ min2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        // // Problem 1
        // // Find the total number of pairs whose sum is equal to the given target
        // int[] array1 = new int[n];
        // arr2.take_input(array1);
        // System.out.println("Enter the target value");
        // int target = sc.nextInt();
        // target_value(array1, target);

        // // problem 2
        // // find the number of triplets equal to the target sum
        // int[] array2 = new int[n];
        // arr2.take_input(array2);
        // System.out.println("Enter the value of the target");
        // int b = sc.nextInt();
        // System.out.println("Total number of triplets are:
        // "+targetValueTriplet(array2, b));

        // // problem 3
        // // Find the unique element in the array
        // int [] array3 = new int[n];
        // arr2.take_input(array3);
        // System.out.println("Unique element is:"+uniqueEle(array3));

        // // problem 4
        // // Find the second maximum element in array
        // int [] array4 = new int[n];
        // arr2.take_input(array4);
        // findSecondMaxInt(array4);

        // // problem 5
        // // Find the first duplicate element of the array
        // int array6 [] = new int[n];
        // arr2.take_input(array6);
        // duplicateElement(array6);

        // // Problem 6
        // // Find the last repeating value of the array
        // int array7[] = new int[n];
        // arr2.take_input(array7);
        // lastDuplicateElement(array7);

        // // Problem 7
        // // Find the second smallest element of the array
        // int array8[] = new int[n];
        // arr2.take_input(array8);
        // secondSmallestElement(array8);

        
    }
}
