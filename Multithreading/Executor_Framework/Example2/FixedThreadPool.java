package Multithreading.Executor_Framework.Example2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//FixedThreadPool
//Create a FixedThreadPool of size 3.
//Submit 10 tasks, each sleeping for 1 second before printing "Task X done by Thread Y".
// Check if only 3 tasks run at the same time.

public class FixedThreadPool {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 0; i<=9; i++){
            int task = i;  // needed because of lambda
            executor.submit(()->{
                String ThreadName =  Thread.currentThread().getName();
                System.out.println("Task " + task + " is running on " + ThreadName);
                try {
                    Thread.sleep(1000);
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
