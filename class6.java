import java.util.Scanner;
public class class6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no.");
        int a = sc.nextInt();
            switch(a){
                case 1:
                    System.out.println("Monday");
                    break;
                case 2:
                    System.out.println("Tuesday");
                    break;
                case 3:
                    System.out.println("Wednesday");
                    break;
                case 4:
                    System.out.println("Thrusday");
                    break;
                case 5:
                    System.out.println("Friday");
                    break;
                case 6:
                    System.out.println("Saturday");
                    break;
                case 7:
                    System.out.println("Sunday");
                    break;
                default:
                    System.out.println("Error");
            }
        // if (a%3==0 || a%5==0) {
        //     System.out.println("divisible by one of the numbers");

        // }
        // else{
        //     System.out.println("Not divisible by any of them");
        // }
        // if (a % 2==0 && a%3!=0) {
        //     System.out.println("even");
        // }
        // else if(a%2==0 && a%3==0){
        //     System.out.println("even and diviible");
        // }
        // else{
        //     System.out.println("odd");
        // }
        // if (a%2==0) {
        //     System.out.println("even");
        // }
        // else{
        //     System.out.println("odd");
        // }
        // if (a<12) {
        //     System.out.println("child");
        // }
        // else if(a>12 && a<18){
        //     System.out.println("teenager");
        // }
        // else{
        //     System.out.println("Adult");
        // }
        // String result;
        // result = (a%2==0)? "even" : "odd";
        // System.out.println(result);
        
    }
}
