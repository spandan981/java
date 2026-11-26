class NumberRange extends Exception 
{
    NumberRange(String msg) {
        super(msg);
    }
}

public class My_Exception {
    public static void main(String args[]) {
        try 
        {
            int x=60;
            if (x < 20 || x > 100) {
                throw new NumberRange("Enter a number between 20 and 100 ");
            }
        } catch (NumberRange e) {
            e.printStackTrace();
        }
    }
}