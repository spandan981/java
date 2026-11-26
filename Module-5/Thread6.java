class One extends Thread 
{ 
    public void run() 
    {
        for (int n = 0; n < 20; n++) {
            System.out.println("I am in child thread: " + n);
        }
        System.out.println("Exit child thread");
    }
}
public class Thread6 
{
    public static void main(String[] args) throws InterruptedException {
        One o1 = new One(); // Create object of child thread class
        o1.start();         // run() will be in the queue
        System.out.println("I am in main thread");
        Thread.sleep(10);   // Pause main thread for 10 milliseconds
        System.out.println("Exit main thread");
    }
}