package Multithreading.Executor_Framework.Example3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
CachedThreadPool
Use a CachedThreadPool.
Submit 15 quick tasks (just print something).
Observe how many different threads get created.
 */
public class CachedThreadPool {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newCachedThreadPool();

        for (int i = 0; i<=9; i++){
            int task = i;  // needed because of lambda
            executor.submit(()->{
                String ThreadName =  Thread.currentThread().getName();
                System.out.println("Task " + task + " is running on " + ThreadName);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Task " + task + " completed by " + ThreadName);
            });

        }
        // Shutdown the executor after submitting all tasks
        executor.shutdown();
    }

}
