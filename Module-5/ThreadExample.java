import java.util.*;

// Create a class that extends Thread
class MyThread extends Thread {
    // Override the run() method
    @Override
    public void run()
     {
        for (int i = 1; i <= 3; i++) 
        {
            System.out.println("Thread is running... " + i);
        }
    }
}
// Main class
public class ThreadExample {
    public static void main(String[] args) {
        MyThread t = new MyThread(); // Create thread object --> NEW state
        t.start();                   // Start the thread --> RUNNABLE -> RUNNING
        System.out.println("Main thread is running...");
    }
}