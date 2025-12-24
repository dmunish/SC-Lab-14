/**
 * Lab Task 1: Introduction to Multithreading
 * Objective: To create and execute multiple threads in Java.
 * 
 * This program creates two threads:
 * - Thread 1: Prints numbers from 1 to 10
 * - Thread 2: Prints squares of numbers from 1 to 10
 */

// Thread 1: Prints numbers from 1 to 10
class NumberPrinter extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
            try {
                Thread.sleep(100); // Small delay to see concurrent execution
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Thread 2: Prints squares using Runnable interface
class SquarePrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square of " + i + ": " + (i * i));
            try {
                Thread.sleep(100); // Small delay to see concurrent execution
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class LabTask1 {
    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Introduction to Multithreading ===\n");
        
        // Creating threads
        NumberPrinter numberThread = new NumberPrinter();
        Thread squareThread = new Thread(new SquarePrinter());
        
        // Starting threads - they will run concurrently
        numberThread.start();
        squareThread.start();
        
        try {
            // Wait for both threads to complete
            numberThread.join();
            squareThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n=== Both threads completed execution ===");
    }
}
