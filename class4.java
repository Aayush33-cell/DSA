import java.util.Scanner;
class age_cal
{
    int a;
    void age_calculator(int a)
    {
        int b;
        b = 2025 - a;
        System.out.println("you are "+b+" years old");
    }
}

public class class4 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        //int age;
        //String name;
        // System.out.println("Enter your name");
        // name = sc.next();
        // System.out.println("Hello "+name);
        // age_cal x = new age_cal();
        // System.out.println("Enter your year of birth: ");
        // age = sc.nextInt();
        // x.age_calculator(age);
        // System.out.println("What day is today");
        // name = sc.nextLine();
        // System.out.println("ok");

        // int a,b,sum;
        // System.out.println("Enter first number");
        // a = sc.nextInt();
        // System.out.println("Enter second number");
        // b = sc.nextInt();
        // sum = a + b;
        // System.out.println("sum is "+sum);

        //simple interest calculation
        // double p,r,t;
        // System.out.println("Enter the principal amount");
        // p = sc.nextDouble();
        // System.out.println("Enter the rate of interest");
        // r = sc.nextDouble();
        // System.out.println("Enter the time period in years/");
        // t = sc.nextDouble();
        // double si = (p*r*t)/100;
        // System.out.println("Your simple interest will be:"+si);

        System.out.println("Enter a word");
        char ch = sc.next().charAt(0);
        System.out.println(ch);
        
    }
}