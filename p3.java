import java.util.concurrent.locks.*;

class SharedResource {
    private int data = 0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    public void read(int id) {
        lock.readLock().lock();
        try {
            System.out.println("Reader " + id + " reads: " + data);
            Thread.sleep(500);
        } catch (Exception e) {}
        finally {
            lock.readLock().unlock();
        }
    }

    public void write(int id) {
        lock.writeLock().lock();
        try {
            data++;
            System.out.println("\tWriter " + id + " writes: " + data);
            Thread.sleep(500);
        } catch (Exception e) {}
        finally {
            lock.writeLock().unlock();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SharedResource s = new SharedResource();

        // 5 Readers
        for (int i = 1; i <= 5; i++) {
            int id = i;
            new Thread(() -> {
                while (true) s.read(id);
            }).start();
        }

        // 2 Writers
        for (int i = 1; i <= 2; i++) {
            int id = i;
            new Thread(() -> {
                while (true) s.write(id);
            }).start();
        }
    }
}
