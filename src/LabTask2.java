/**
 * Lab Task 2: Thread Synchronization
 * Objective: To implement thread synchronization to avoid race conditions.
 * 
 * This program creates three threads that increment a shared counter 100 times each.
 * Synchronization ensures the final counter value is 300.
 */

// Shared counter class with synchronized method
class SharedCounter {
    private int counter = 0;
    
    // Synchronized method to ensure thread-safe increment
    public synchronized void increment() {
        counter++;
    }
    
    public int getCounter() {
        return counter;
    }
}

// Thread class that increments the counter
class CounterThread extends Thread {
    private SharedCounter sharedCounter;
    private String threadName;
    
    public CounterThread(SharedCounter sharedCounter, String threadName) {
        this.sharedCounter = sharedCounter;
        this.threadName = threadName;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            sharedCounter.increment();
        }
        System.out.println(threadName + " completed 100 increments");
    }
}

public class LabTask2 {
    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Thread Synchronization ===\n");
        
        // Create shared counter object
        SharedCounter sharedCounter = new SharedCounter();
        
        // Create three threads
        CounterThread thread1 = new CounterThread(sharedCounter, "Thread-1");
        CounterThread thread2 = new CounterThread(sharedCounter, "Thread-2");
        CounterThread thread3 = new CounterThread(sharedCounter, "Thread-3");
        
        // Start all threads
        thread1.start();
        thread2.start();
        thread3.start();
        
        try {
            // Wait for all threads to complete
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Display final counter value
        System.out.println("\n=== Results ===");
        System.out.println("Expected Counter Value: 300");
        System.out.println("Actual Counter Value: " + sharedCounter.getCounter());
        
        if (sharedCounter.getCounter() == 300) {
            System.out.println("✓ Synchronization successful!");
        } else {
            System.out.println("✗ Race condition detected!");
        }
    }
}
