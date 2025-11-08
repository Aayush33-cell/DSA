import java.util.Scanner;
public class numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // binary to decimal
        System.out.println("Enter the binary number");
        int binary = sc.nextInt();
        int ansb = 0;
        int pwb = 1;

        while(binary!=0){
            ansb+=((binary % 10)*pwb);
            binary/=10; 
            pwb*=2;
        }
        System.out.println(ansb);
        // decimal to binary
        System.out.println("Enter the decimal number");
        int decimal = sc.nextInt();

        int ansd = 0;
        int pwd = 1;

        while(decimal>0){
            int parity=(decimal%2);
            ansd+=parity*pwd;
            pwd*=10;
            decimal/=2;
        }
        System.out.println(ansd);
        sc.close();
    }
}
