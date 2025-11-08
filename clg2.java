import java.util.*;

public class clg2 {
    public static void main(String[] args) {
        Scanner scn  = new Scanner(System.in);
        boolean condition = true;
        while (condition) {
            try{
                String input = scn.nextLine();
                int num = 4;
                int input2 = Integer.parseInt(input);
                int sum=input2+num;
                System.out.println(sum);
            }catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Invalid number");
                condition = false;
                scn.close();
            }
        }
    }
}
