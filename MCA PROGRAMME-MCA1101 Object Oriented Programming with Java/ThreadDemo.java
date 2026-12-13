class WorkerThread extends Thread {
    
    public WorkerThread(String name) {
        super(name);
    }

    public void run() {
        System.out.println(getName() + " " + getPriority());
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        WorkerThread t1 = new WorkerThread("Thread 1");
        t1.setPriority(1);

        WorkerThread t2 = new WorkerThread("Thread 2");
        t2.setPriority(5);
        
        WorkerThread t3 = new WorkerThread("Thread 3");
        t3.setPriority(10);

        t1.start();
        t2.start();
        t3.start();
        
        t1.run();
        t2.run();
        t3.run();
    }
}