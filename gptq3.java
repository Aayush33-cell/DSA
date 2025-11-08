import java.util.*;

interface shape{
    abstract void area();
}
class triangle implements shape{
    int base;
    int height;
    public void area(){
        double a = 0.5*base*height;
        System.out.println("Area of Triangle = "+a);
    }
}

class circle implements shape{
    int radius;
    public void area(){
        double a = 3.14*radius*radius;
        System.out.println("Area of circle = "+a);
    }
}

class rectangle implements shape{
    int length;
    int breadth;
    public void area(){
        double a = length * breadth;
        System.out.println("Area of rectangle = "+a);
    }
}

public class gptq3 {
    public static void main(String[] args) {
        triangle t1 = new triangle();
        System.out.println("Enter the base of triangle");
        Scanner sc = new Scanner(System.in);
        t1.base = sc.nextInt();
        System.out.println("Enter the height of the triangle");
        t1.height = sc.nextInt();
        t1.area();

        circle c1 = new circle();
        System.out.println("Enter the radius of the circle");
        c1.radius = sc.nextInt();
        c1.area();

        rectangle r1 = new rectangle();
        System.out.println("Enter the length of the rectangle");
        r1.length = sc.nextInt();
        System.out.println("Enter the breadth of the rectangle");
        r1.breadth = sc.nextInt();
        r1.area();
        
        sc.close();
    }
}
