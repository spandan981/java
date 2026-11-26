class Parent
{
    public void parentPrint()
    {
        System.out.println("Parent print called");
    }

    public static void staticMethod()
    {
        System.out.println("Parent static method called");
    }
}

public class SubclassReference extends Parent
{
    @Override
    public void parentPrint()
    {
        System.out.println("Child print called");
    }

    public static void staticMethod()
    {
        System.out.println("Child static method called");
    }

    public static void main(String[] args)
    {
        // Parent reference, Child object
        Parent obj = new SubclassReference();

        obj.parentPrint();
        obj.staticMethod();

        // Parent reference, Parent object
        Parent obj1 = new Parent();

        obj1.parentPrint();
        obj1.staticMethod();

        // Child reference, Child object
        SubclassReference obj3 = new SubclassReference();

        obj3.parentPrint();
        obj3.staticMethod();
    }
}