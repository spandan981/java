public class PrivateDemo {

    private int a = 101;
    private String s = "TutorialRide";

    public void show() {
        System.out.println("Private int a = " + a);
        System.out.println("String s = " + s);
    }

    public static void main(String[] args) {

        PrivateDemo pd = new PrivateDemo();

        pd.show();

        System.out.println(pd.a + " " + pd.s);
    }
}