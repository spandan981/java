package shapes;
public class Rectangle
{
    public double length;
    double width;              // default access
    public Rectangle(double length, double width)
    {
        this.length = length;
        this.width = width;
    }

    public double area()
    {
        return length * width;
    }

    double perimeter()
    {
        return 2 * (length + width);
    }
}
