package Multithreading.Executor_Framework.Example7;

/*
ShutdownNow Example
Submit tasks that sleep for 5 seconds.
Call shutdownNow() immediately.
👉 Observe which tasks complete and which are interrupted.
 */
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutDownNow {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        for (int i = 1 ; i<=6; i++){
            int sqaureRoot = i*i;
            int finalI = i; // final is used because we want to pass it in submit methoad
            executorService.submit(()-> {String ThreadName = Thread.currentThread().getName();
            System.out.println("Square Root of " + finalI + " is " + sqaureRoot  +" "+ ThreadName );
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    System.out.println("Task " + finalI + " was interrupted!");
                }
            });
        }
             // Call shutdownNow and get the list of tasks that never started
             List<Runnable> notStarted = executorService.shutdownNow();

             // Print how many tasks were never started
             System.out.println("Tasks that never started: " + notStarted.size());

             System.out.println("Executor has been shut down.");


    }
}
