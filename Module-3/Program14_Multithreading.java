public class Program14_Multithreading 
{
    public static void main(String[] args) throws InterruptedException 
    {
        // Thread creation using Thread
        OrderThread t1 = new OrderThread();

        // Thread creation using Runnable
        Thread t2 = new Thread(new PackageTask());

        System.out.println("Starting threads...");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // Synchronized counter
        Counter c = new Counter();

        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++)
                c.increment();
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 1000; i++)
                c.increment();
        });

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("Final count = " + c.getCount());
    }
}
// Creating thread by extending Thread
class OrderThread extends Thread {

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Processing order " + i);

            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
// Creating thread using Runnable
class PackageTask implements Runnable 
{
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Packaging item " + i);

            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
// Shared resource
class Counter 
{
    private int count = 0;
    public synchronized void increment() {
        count++;
    }
    public int getCount() {
        return count;
    }
}
