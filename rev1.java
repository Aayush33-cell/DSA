import java.util.*;
public class rev1 {
    public static void main(String[] args)
    {
        /*System.out.println("Enter the cost price of the product");
        Scanner sc = new Scanner(System.in);
        int cp = sc.nextInt();
        System.out.println("Enter the sp of the product");
        int sp = sc.nextInt();
        int profit = sp - cp;
        if (profit>cp) {
            System.out.println("you earned a profit of: "+profit);
        }
        else{
            System.out.println("you faced a loss of: "+profit);
        }*/
        System.out.println("Enter the lenth of the rectangle");
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        System.out.println("Enter the breadth of the rectangle");
        int brth = sc.nextInt();
        int area = len * brth;
        int perimeter = 2*(len + brth);
        System.out.println("area = "+area);
        System.out.println("perimeter = "+perimeter);
        if (area > perimeter) {
            System.out.println("The area is bigger than the perimeter by:   "+(area - perimeter));
        }
        else if (area < perimeter) {
            System.out.println("The perimeter is bigger than the area:  "+(perimeter - area));
        }
        else{
            System.out.println("The area and perimeter are equal  ");
        }
    }
}
