import java.util.Arrays;
import java.util.Scanner;

public class arr2 {

    static void take_input(int[] arr){
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i<arr.length;i++){
            // System.out.println("Enter the value of the array of index "+i);
            arr[i] = sc.nextInt();
        }
    }
    
    static void print_array(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    static void findElement(int[] arr,int eleToFind){
        int f = 0;
        for(int i = 0;i<arr.length;i++){
            if (arr[i] == eleToFind) {
                f++;
            }
        }
        System.out.println("Frequency of "+eleToFind+" in the array is "+f);
    }

    static void lastOccerence(int[] arr,int eleToSearch){
        int f = -1;
        for(int i =0;i<arr.length;i++){
            if (arr[i]==eleToSearch) {
                f = i;
            }
        }
        System.out.println("Last index of the element is "+f);
    }
    
    static void greaterThanX(int[] arr,int X){
        int f = 0;
        for(int i = 0;i<arr.length;i++){
            if (arr[i]>X) {
                f++;
            }
        }
        System.out.println("There are "+f+" elements bigger than "+X);
    }

    static void IsSorted(int[] arr){
        boolean check = true;
        for(int i = 1;i<arr.length;i++){
            if (arr[i]<arr[i-1]){
                check = false;
                break;
            }
        }
        if (check == true) {
            System.out.println("Sorted");
        }
        else{
            System.out.println("Not sorted");
        }
    }

    static int[] greatestSmallest(int[] arr,int n){
        Arrays.sort(arr);
        int[] arrLiteral = {arr[0],arr[n-1]};
        return arrLiteral;
    }

    static int[] KthSmallest(int[] arr,int k){
        Arrays.sort(arr);
        int[] arrl = new int[k];
        for(int i = 0;i<k;i++){
            arrl[i] = arr[i];
        }
        return arrl;
        
    }

    static int[] KthGreatest(int[] arr,int k){
        Arrays.sort(arr);
        int[] arrl = new int[k];
        for(int i = arr.length;i<k;i--){
            arrl[i] = arr[i];
        }
        return arrl;
        
    }



    public static void main(String[] args){
        // Taking input in array
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the size of array");
        // int n = sc.nextInt();
        // int arrt [] = new int[5];
        // arrt[0] = 60;
        // arrt[1] = 24;
        // arrt[2] = 91;
        // arrt[3] = 62;
        // arrt[4] = 76;

        // int[] arrc = Arrays.copyOf(arrt, 4);
        // int[] arrc = Arrays.copyOfRange(arrt, 1, 4);
        // print_array(arrt);
        // print_array(arrc);
        // for(int i = 0;i<5;i++){
        //     System.out.println("Enter the value of the array for the index "+i);
        //     arrt[i] = sc.nextInt();
        // }
        // for(int i=0;i<n;i++){
        //     System.out.println("You entered the value "+arrt[i]+" at "+i);
        // }
        // System.out.println("Original Array");
        // print_array(arrt);

        // System.out.println("Copied Array");
        // print_array(arrc);

        // arrc[0] = 8;
        // arrc[1] = 9;
        // System.out.println("original array after changing");
        // print_array(arrt);

        // System.out.println("copied array after changing");
        // print_array(arrc);


        //  Problem 1
        // int[] array_find = new int[5];
        // array_find[0] = 5;
        // array_find[1] = 3;
        // array_find[2] = 6;
        // array_find[3] = 5;
        // array_find[4] = 1;
        // System.out.println("This is the Array");
        // print_array(array_find);
        // System.out.println("Enter the element to find its frequency");
        // int o = sc.nextInt();
        // findElement(array_find, o);

        // problem 2
        // System.out.println("Enter the size of the array");
        // int size = sc.nextInt();
        // int[] arrLastIndex = new int[size];
        // take_input(arrLastIndex);
        // System.out.println("Enter the Element to find it's last occerence");
        // int eleToFind = sc.nextInt();
        // lastOccerence(arrLastIndex, eleToFind);

        // Problem 3
        // System.out.println("Enter the size of array");
        // int size = sc.nextInt();
        // int[] array_greater = new int[size];
        // take_input(array_greater);
        // System.out.println("Enter the element for comparison");
        // int eleForComparison = sc.nextInt();
        // greaterThanX(array_greater, eleForComparison);

        // problem 4
        // System.out.println("Enter the size of array");
        // int size = sc.nextInt();
        // int[] arrs = new int[size];
        // take_input(arrs);
        // IsSorted(arrs);

        // Problem 5
        // System.out.println("Enter the size of array");
        // int size = sc.nextInt();
        // int[] arrayGreatestSmallest = new int[size];
        // take_input(arrayGreatestSmallest);
        // int[] ans = greatestSmallest(arrayGreatestSmallest, size);
        // System.out.println("Smallest Element: "+ans[0]);
        // System.out.println("Greatest Element: "+ans[1]);

        // Problem 6
        // System.out.println("Enter the size of the array");
        // int size = sc.nextInt();
        // int arrayKthSmallest[] = new int[size];
        // take_input(arrayKthSmallest);
        // System.out.println("Enter the value of k for smallest elements of the array ");
        // int k = sc.nextInt();
        // System.out.println("Enter the value of k for Greatest elements of the array ");
        // int l = sc.nextInt();
        // int[] ans = KthSmallest(arrayKthSmallest, k);
        // int[] ans2 = KthGreatest(arrayKthSmallest, l);
        // System.out.println("Smallest Elements are:");
        // print_array(ans);
        // System.out.println("Greatest Elements are");
        // print_array(ans2);

        sc.close();
    }
}
