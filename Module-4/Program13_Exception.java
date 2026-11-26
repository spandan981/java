public class Program13_Exception 
{
    public static void main(String[] args) 
    {
        BankAccount b = new BankAccount(1000);
        // Custom exception, throw, throws and finally
        try 
        {
            b.withdraw(1200);
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
        finally 
        {
            System.out.println("Transaction completed.");
        }
        // Multiple catch blocks
        try {
            int n = Integer.parseInt("abc");
            System.out.println(10 / n);
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid number");
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        // Rethrow
        try {
            test();
        }
        catch (ArithmeticException e) {
            System.out.println("Rethrown exception caught");
        }
        // Exception hierarchy
        System.out.println("Hierarchy: Exception -> Throwable -> Object");
        // Uncaught exception
        System.out.println("Uncaught exception will stop the program.");
        // int x = 10 / 0;     // Uncomment to demonstrate
    }
   static void test() {
           try {
            int x = 10 / 0;
        }
        catch (ArithmeticException e) 
        {
            throw e;           // Rethrow
        }
    }
}
// Custom checked exception
class InsufficientFundsException extends Exception 
{
    InsufficientFundsException(String msg) {
        super(msg);
    }
}
// Bank Account
class BankAccount {
       int balance;
    BankAccount(int balance) 
    {
        this.balance = balance;
    }
    void withdraw(int amount) throws InsufficientFundsException {
        if (amount > balance)
            throw new InsufficientFundsException("Insufficient balance");
        balance -= amount;
    }
}
