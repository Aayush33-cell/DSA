import java.util.*;
public class class7 {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Input the number");
        // int n = sc.nextInt();
        int num = 1;
        // int sum = 0;
        // while (num<=n) {
        //     sum += num;
        //     num++;            
        // }
        // System.out.println(sum);
        // for(int i =1;i<=100;i++){
        //     if (i%5==0 && i%7==0) {
        //         System.out.println(i);
        //         break;
        //     }
        // }
        // while (true) {
        //     if (num%5==0 && num%7==0) {
        //         System.out.println(num);
        //         break;
        //     }
        //     num++;
        // }
        // for(int i =1;i<=50;i++){
        //     if (i%3==0) {
        //         continue;
        //     }
        //     System.out.print(i+",");
            
        // }
        outer:for(int i = 0;i<10;i++){
            inner:for(int j = 0;j<5;j++){
                break outer;
            }
        }


        // sc.close();
    }
}
