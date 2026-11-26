class Test
{
    interface Sample
    {
        void show();
    }
}

class A7 implements Test.Sample
{
    public void show()
    {
        System.out.println("show method of interface Sample");
    }

    public static void main(String[] args)
    {
        A7 a = new A7();
        a.show();
    }
}
