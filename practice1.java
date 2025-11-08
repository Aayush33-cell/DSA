import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class practice1 {

    public static List<List<Integer>> threeSum(int arr[],int target){
        List<List<Integer>> mList = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                for (int k = j+1; k < arr.length; k++) {
                    if (arr[i]+arr[j]+arr[k] == target) {
                        List<Integer> alist = new ArrayList<>();
                        alist.add(arr[i]);
                        alist.add(arr[j]);
                        alist.add(arr[k]);
                        mList.add(alist);
                    }
                }
            }
        }
        return mList;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        
        int[] array = new int[n];
        arr2.take_input(array);
        System.out.println("Enter the target value");
        int target = sc.nextInt();
        List<List<Integer>> result = threeSum(array, target);

        // Print all elements of the list of lists
        for (List<Integer> triplet : result) {
            for (Integer num : triplet) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

    }
    
}
