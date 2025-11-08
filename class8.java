import java.util.Scanner;
public class class8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        float n = sc.nextFloat();
        
        // .....................count the number of digits in a number....................................
        // int countOfNumbers = 0;
        // while (n>0) {
        //     n = n/10;
        //     countOfNumbers++;            
        // }
        // System.err.println("Number of Digits = "+countOfNumbers);
        
        // .....................Adding all the digits in a number...................................
        // int individualNum ;
        // int sumNum = 0;
        // while (n>0){
        //     individualNum = n % 10;
        //     n = n/10;
        //     sumNum = sumNum + individualNum;
        // }
        // System.out.println("Sum of numbers = "+ sumNum);

        // ...................Reversing a number.........................
        // int a = n;
        // int b = 0;
        // while (n>0) {
        //     a = n % 10;
        //     b = (b* 10) + a; 
        //     n = n/10;
        // }
        // System.out.println(b);

        // .................find the sum of the following series...............
        // S = 1-2+3-4...n;
        // int s = 0;
        // for(int i = 0;i<=n;i++){
        //     if (i%2==0) {
        //         s -= i;
        //     }
        //     else{
        //         s += i;
        //     }
        // }
        // System.out.println("Series = " + s);

        //..................factorial.....................
        // int fact = 1;
        // for (int i = n; i >= 1; i--) {
        //     fact *= i;            
        // }
        // System.out.println(fact);

        //"................a to the power b..............."
        float b = sc.nextFloat();
        float c = 1.00f;
        for (int i = 0; i < b; i++) {
            c *= n;
        }
        System.out.println(c);

        sc.close();
    }

}
