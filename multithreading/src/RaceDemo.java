import java.util.concurrent.atomic.AtomicInteger;
public class RaceDemo {
    static AtomicInteger counter = new AtomicInteger();
    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                counter.incrementAndGet();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                counter.incrementAndGet();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        long time = System.currentTimeMillis() - start;
        System.out.println("Expected: 200000, Actual: " + counter.get() + ", Time: " + time + " ms");
    }
}