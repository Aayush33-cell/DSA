import java.util.*;

public class class1 {

    public static void main(String[] args) {
        int radius;
        double pi = 3.1415;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle");
        radius = sc.nextInt();
        double result = pi * radius * radius;
        System.out.println("you have entered "+result);
        sc.close();
    }
}