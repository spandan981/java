interface Test
{
    interface Sample
    {
        void show();
    }
}

class A8 implements Test.Sample
{
    public void show()
    {
        System.out.println("show method of interface Sample");
    }

    public static void main(String[] args)
    {
        A8 a = new A8();
        a.show();
    }
}
