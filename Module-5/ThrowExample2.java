public class ThrowExample2 
{
    int a = 10;
    int b = 0;

    void divide() throws ArithmeticException, NullPointerException 
    {
        if (a == 0) 
        {
            throw new ArithmeticException("canot be zero");
        } 
        else 
        {
            int res = a / b;
            System.out.println(res);
        }
    }

    public static void main(String[] args) 
    {
        ThrowExample d = new ThrowExample();
        try 
        {
            d.divide();
        } 
        catch (ArithmeticException e) 
        {
            System.out.println(e);
        }
    }
}