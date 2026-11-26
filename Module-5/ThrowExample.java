public class ThrowExample 
{
    int a = 0;
    int b = 15;

    void divide() {
        if (a == 0) {
            // Explicitly throwing an exception manually
            throw new ArithmeticException("canot be zero");
        } 
        else 
        {
            int res = a / b;
            System.out.println(res);
        }
    }

    public static void main(String[] args) {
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