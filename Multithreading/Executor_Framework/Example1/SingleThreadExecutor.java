package Multithreading.Executor_Framework.Example1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Create a SingleThreadExecutor and submit 5 tasks that print the task number and thread name.
// Observe whether they run one after another or in parallel.
public class SingleThreadExecutor {
    public static void main(String[] args) {
        // Create a fixed thread pool with 3 threads
        ExecutorService executor =Executors.newSingleThreadExecutor();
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
