package Multithreading.Executor_Framework.Example6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/*
Shutdown Example
Create a FixedThreadPool.
Submit 5 tasks that print their names.
Call shutdown() and then try submitting one more task.
👉 Check what happens.
 */
public class ShutDownexample {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        for (int i = 0; i <= 5; i++) {
            int task = i;  // needed because of lambda
            executorService.submit(() -> {
                String ThreadName = Thread.currentThread().getName();
                System.out.println("Task " + task + " is running on " + ThreadName);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Task " + task + " completed by " + ThreadName);
            });

        }
          executorService.shutdown();
          System.out.println("Executor has been shut down.");

            try {
                executorService.submit(() -> {
                    System.out.println("This task will not run!");
                });
            }catch (RejectedExecutionException e){
                System.out.println("Task rejected because executor is shut down");
            }






    }
}




