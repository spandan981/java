public class Program14_Multithreading {
    public static void main(String[] args) throws InterruptedException 
    {
       // Creating two threads
        OrderThread t1 = new OrderThread();
        Thread t2 = new Thread(new PackageTask());
        System.out.println("Starting threads...");
        // Starting threads
        t1.start();
        t2.start();
        // Wait for both threads to finish
        t1.join();
        t2.join();
        System.out.println("Both threads completed.");
    }
}
// Thread 1 - Extending Thread
class OrderThread extends Thread {

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Processing order " + i);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
// Thread 2 - Implementing Runnable
class PackageTask implements Runnable 
{
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Packaging item " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}