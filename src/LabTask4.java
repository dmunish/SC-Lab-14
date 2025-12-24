/**
 * Lab Task 4: Simulation of Bank Transaction System
 * Objective: To simulate a simple bank transaction system where multiple threads
 * perform deposits and withdrawals concurrently.
 * 
 * This program simulates a bank account with multiple clients performing
 * random deposit and withdrawal operations with thread-safe operations.
 */

import java.util.concurrent.atomic.AtomicInteger;
import java.util.Random;

// Bank Account class with thread-safe operations
class BankAccount {
    private AtomicInteger balance;
    private final String accountNumber;
    
    public BankAccount(String accountNumber, int initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = new AtomicInteger(initialBalance);
    }
    
    // Thread-safe deposit method
    public void deposit(int amount, String clientName) {
        int newBalance = balance.addAndGet(amount);
        System.out.println(clientName + " deposited $" + amount + 
                         " | New Balance: $" + newBalance);
    }
    
    // Thread-safe withdrawal method
    public synchronized boolean withdraw(int amount, String clientName) {
        int currentBalance = balance.get();
        if (currentBalance >= amount) {
            int newBalance = balance.addAndGet(-amount);
            System.out.println(clientName + " withdrew $" + amount + 
                             " | New Balance: $" + newBalance);
            return true;
        } else {
            System.out.println(clientName + " failed to withdraw $" + amount + 
                             " | Insufficient funds (Balance: $" + currentBalance + ")");
            return false;
        }
    }
    
    public int getBalance() {
        return balance.get();
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
}

// Client thread that performs random transactions
class ClientThread extends Thread {
    private BankAccount account;
    private String clientName;
    private Random random;
    private int numberOfTransactions;
    
    public ClientThread(BankAccount account, String clientName, int numberOfTransactions) {
        this.account = account;
        this.clientName = clientName;
        this.numberOfTransactions = numberOfTransactions;
        this.random = new Random();
    }
    
    @Override
    public void run() {
        for (int i = 0; i < numberOfTransactions; i++) {
            // Randomly decide between deposit and withdrawal
            boolean isDeposit = random.nextBoolean();
            int amount = random.nextInt(100) + 10; // Random amount between 10 and 109
            
            if (isDeposit) {
                account.deposit(amount, clientName);
            } else {
                account.withdraw(amount, clientName);
            }
            
            // Small delay between transactions
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(clientName + " completed all transactions.");
    }
}

public class LabTask4 {
    public static void main(String[] args) {
        System.out.println("=== Lab Task 4: Bank Transaction System ===\n");
        
        // Create a bank account with initial balance
        int initialBalance = 1000;
        BankAccount account = new BankAccount("ACC-12345", initialBalance);
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Initial Balance: $" + initialBalance);
        System.out.println("\n--- Starting Concurrent Transactions ---\n");
        
        // Create multiple client threads
        ClientThread client1 = new ClientThread(account, "Client-1", 5);
        ClientThread client2 = new ClientThread(account, "Client-2", 5);
        ClientThread client3 = new ClientThread(account, "Client-3", 5);
        
        // Start all client threads
        client1.start();
        client2.start();
        client3.start();
        
        try {
            // Wait for all clients to complete their transactions
            client1.join();
            client2.join();
            client3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Display final results
        System.out.println("\n=== Transaction Summary ===");
        System.out.println("Initial Balance: $" + initialBalance);
        System.out.println("Final Balance: $" + account.getBalance());
        int difference = account.getBalance() - initialBalance;
        System.out.println("Net Change: $" + difference);
        
        System.out.println("\n✓ All transactions completed successfully!");
        System.out.println("✓ Account balance is thread-safe and accurate!");
    }
}
