import java.util.Scanner;

public class patterns2 {
    public static void main(String[] args) {
        // for(int i = 0;i<4;i++){
        //     char ch = 'A';
        //     for(int j = 0;j<4;j++){
        //         System.out.print((char)('A'+j));
        //     }
        //     System.out.println();
        // }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of rows");
        int r = sc.nextInt();
        System.out.println("Enter the no. of columns");
        int c = sc.nextInt();
        // int n=1;
        // for(int i = 0;i<r;i++){
            
        //     for(int j = 1;j<c;j++){
        //         System.out.print(n+" ");
        //         n++;
        //     }
            
        //     System.out.println();
        // }
        // n = n+c;
        // char ch='A';
        // for(int i = 0;i<r;i++){
            
        //     for(int j = 1;j<c;j++){
        //         System.out.print(ch+" ");
        //         ch++;
        //     }
            
        //     System.out.println();
        // }
        // ch = (char)(ch + c);
        // for(int i = 0;i<=r;i++){
            
        //     for(int j = 1;j<=i+1;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        // for(int i = 1;i<=r;i++){
            
        //     for(int j = 1;j<=i;j++){
        //         System.out.print(i);
        //     }
        //     System.out.println();
        // }
        // for(int i = 0;i<r;i++){
        //     char ch = 'A';
        //     for(int j = 0;j<i+1;j++){
        //         System.out.print((char)(ch+i));
        //     }
        //     System.out.println();
        // }
        // for(int i =0;i<=r;i++){
        //     for(int j = 1 ;j<=i+1;j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }
        // for(int i =1;i<=r;i++){
        //     for(int j = i;j>=1;j--){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }
        // int n=1;
        // for(int i =0;i<r;i++){
        //     for(int j = 0;j<i+1;j++){
        //         System.out.print(n+" ");
        //         n=n+1;
        //     }
        //     System.out.println();
        // }
        char ch = 'A';
        for(int i =0;i<r;i++){
            for(int j = 0;j<=i;j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
