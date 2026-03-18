public class SimpleThread extends Thread {
    private String threadName;
    private int count;

    public SimpleThread(String name, int count) {
        this.threadName = name;
        this.count = count;
    }

    @Override
    public void run() {
        System.out.println(threadName + " starting...");
        for (int i = 1; i <= count; i++) {
            System.out.println(threadName + ": Count " + i);
            try {
                Thread.sleep(500); // Sleep 500ms
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
                return;
            }
        }
        System.out.println(threadName + " finished!");
    }

    public static void main(String[] args) {
        System.out.println("Main thread starting...");
        
        SimpleThread thread1 = new SimpleThread("Thread-1", 5);
        SimpleThread thread2 = new SimpleThread("Thread-2", 3);
        
        thread1.start();
        thread2.start();
        
        // Wait for both threads to complete
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main interrupted.");
        }
        
        System.out.println("All threads finished. Main ending.");
    }
}
