package app;

import shapes.Rectangle;
import static java.lang.Math.PI;
import static java.lang.Math.pow;

public class ShapeDemo
{
    public static void main(String[] args)
    {
        Rectangle r = new Rectangle(10, 5);

        // Public member - accessible from another package
        System.out.println("Length: " + r.length);

        // Public method - accessible from another package
        System.out.println("Area: " + r.area());

        // Default members - NOT accessible from another package
        // System.out.println("Width: " + r.width);
        // System.out.println("Perimeter: " + r.perimeter());

        // Static imports
        double radius = 7;

        System.out.println("Circle Area: " + PI * pow(radius, 2));
    }
}
