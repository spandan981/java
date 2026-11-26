class MyRunnable implements Runnable 
{
    public void run() 
    {
        for (int i = 1; i <= 3; i++) 
        {
            System.out.println("Runnable thread: " + i);
        }
    }
}

// Main class
public class RunnableExample2 {
    public static void main(String[] args) {
        MyRunnable obj = new MyRunnable();    // create Runnable object
        Thread t = new Thread(obj);           // pass Runnable object to Thread
        t.start();                            // start the thread

        System.out.println("Main thread is running...");
    }
}