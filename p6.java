import java.util.concurrent.Semaphore;

public class p6 {
    static final int BUFFER_SIZE = 5;
    static int[] buffer = new int[BUFFER_SIZE];
    static int in = 0, out = 0;
    
    static Semaphore mutex = new Semaphore(1);
    static Semaphore empty = new Semaphore(BUFFER_SIZE);
    static Semaphore full = new Semaphore(0);
    
    static class Producer implements Runnable {
        public void run() {
            for (int i = 1; i <= 10; i++) {
                try {
                    empty.acquire();
                    mutex.acquire();
                    
                    buffer[in] = i;
                    System.out.println("Producer produced: " + i + " at position " + in);
                    in = (in + 1) % BUFFER_SIZE;
                    
                    mutex.release();
                    full.release();
                    
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    static class Consumer implements Runnable {
        public void run() {
            for (int i = 1; i <= 10; i++) {
                try {
                    full.acquire();
                    mutex.acquire();
                    
                    int item = buffer[out];
                    System.out.println("Consumer consumed: " + item + " from position " + out);
                    out = (out + 1) % BUFFER_SIZE;
                    
                    mutex.release();
                    empty.release();
                    
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Producer-Consumer Problem using Threads and Semaphores ===\n");
        
        Thread producerThread = new Thread(new Producer());
        Thread consumerThread = new Thread(new Consumer());
        
        producerThread.start();
        consumerThread.start();
        
        try {
            producerThread.join();
            consumerThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n=== Production and Consumption completed ===");
    }
}
