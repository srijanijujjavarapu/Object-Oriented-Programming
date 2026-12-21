import java.util.Scanner;

public class AreaPerimeter {
    public static void main(String[] args)
     {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Name : J.Srijani");
        System.out.println("Roll Number : AV.SC.U4CSE26106");
        System.out.println("Section : CSE B ");
        System.out.println("Enter the length and breadth of the rectangle ");
        System.out.println("Enter length :");
        double length = Myobj.nextDouble();
        System.out.println("Enter breadth :");
        double breadth = Myobj.nextDouble();
        double area = length * breadth;
        double perimeter = 2 * (length + breadth);
        System.out.println("Area of the rectangle: " + area);
        System.out.println("Perimeter of the rectangle: " + perimeter);
        Myobj.close();
        }
}