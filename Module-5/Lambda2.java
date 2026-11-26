import java.util.*;

// Functional interface with a method to add two numbers
@FunctionalInterface
interface Calculator 
{
    int add(int a, int b);
}

public class Lambda2 {
    public static void main(String[] args) {
        
        // Lambda expression with explicit arguments and multiple statements
        Calculator calc = (int a, int b) -> 
        {
            System.out.println("Adding numbers: " + a + " and " + b); // statement 1
            int sum = a + b;                                           // statement 2
            return sum;                                                // statement 3 (must return)
        };
        
        // Call the lambda expression
        int result = calc.add(10, 20);
        System.out.println("Result = " + result);
    }
}