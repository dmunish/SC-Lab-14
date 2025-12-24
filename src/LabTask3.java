/**
 * Lab Task 3: Concurrent Data Structures
 * Objective: To implement and use thread-safe data structures.
 * 
 * This program simulates concurrent access to shared data structures
 * using CopyOnWriteArrayList and ConcurrentHashMap.
 */

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;

// Thread that writes to the shared list
class ListWriter extends Thread {
    private CopyOnWriteArrayList<String> sharedList;
    private String threadName;
    
    public ListWriter(CopyOnWriteArrayList<String> sharedList, String threadName) {
        this.sharedList = sharedList;
        this.threadName = threadName;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            String item = threadName + "-Item-" + i;
            sharedList.add(item);
            System.out.println(threadName + " added: " + item);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Thread that reads from the shared list
class ListReader extends Thread {
    private CopyOnWriteArrayList<String> sharedList;
    private String threadName;
    
    public ListReader(CopyOnWriteArrayList<String> sharedList, String threadName) {
        this.sharedList = sharedList;
        this.threadName = threadName;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println(threadName + " reading list: " + sharedList);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Thread that writes to the shared map
class MapWriter extends Thread {
    private ConcurrentHashMap<String, Integer> sharedMap;
    private String threadName;
    
    public MapWriter(ConcurrentHashMap<String, Integer> sharedMap, String threadName) {
        this.sharedMap = sharedMap;
        this.threadName = threadName;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            String key = threadName + "-Key-" + i;
            sharedMap.put(key, i * 10);
            System.out.println(threadName + " added: " + key + " = " + (i * 10));
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class LabTask3 {
    public static void main(String[] args) {
        System.out.println("=== Lab Task 3: Concurrent Data Structures ===\n");
        
        // Test 1: CopyOnWriteArrayList
        System.out.println("--- Testing CopyOnWriteArrayList ---");
        CopyOnWriteArrayList<String> sharedList = new CopyOnWriteArrayList<>();
        
        ListWriter writer1 = new ListWriter(sharedList, "Writer-1");
        ListWriter writer2 = new ListWriter(sharedList, "Writer-2");
        ListReader reader1 = new ListReader(sharedList, "Reader-1");
        
        writer1.start();
        writer2.start();
        reader1.start();
        
        try {
            writer1.join();
            writer2.join();
            reader1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nFinal List Size: " + sharedList.size());
        System.out.println("Final List Contents: " + sharedList);
        
        // Test 2: ConcurrentHashMap
        System.out.println("\n--- Testing ConcurrentHashMap ---");
        ConcurrentHashMap<String, Integer> sharedMap = new ConcurrentHashMap<>();
        
        MapWriter mapWriter1 = new MapWriter(sharedMap, "MapWriter-1");
        MapWriter mapWriter2 = new MapWriter(sharedMap, "MapWriter-2");
        
        mapWriter1.start();
        mapWriter2.start();
        
        try {
            mapWriter1.join();
            mapWriter2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nFinal Map Size: " + sharedMap.size());
        System.out.println("Final Map Contents: " + sharedMap);
        
        System.out.println("\n=== All concurrent operations completed successfully ===");
    }
}
