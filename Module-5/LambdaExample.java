interface MyLambda1 
{
    void show(String name);
}

interface MyLambda2 
{
    int add(int a, int b);
}

public class LambdaExample 
{
    public static void main(String[] args) 
    {
        MyLambda1 l2 = (name) -> System.out.println("Hello, " + name + "!");
        l2.show("Akshikha");

        // Two parameters
        MyLambda2 l3 = (a, b) -> a + b;
        System.out.println("Sum: " + l3.add(10, 20));
    }
}