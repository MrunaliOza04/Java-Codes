package Multithreading.Executor_Framework.Example12;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

import java.util.concurrent.Future;

import static java.util.concurrent.Executors.newSingleThreadExecutor;


/*
Submitting Tasks (execute vs submit)
Submit a Runnable using execute() and submit(). Check what each returns.

 */
public class ExecuteVsSubmitDemo  {
    public static void main(String[] args) {

        Runnable task = () -> {
          for (int i = 0; i<=2; i++){
              System.out.println("Mummyyyyyyyyyyyy (TT)");
          }
        };

        ExecutorService executorService = newSingleThreadExecutor();

        executorService.execute(task );


        Future<?> future = executorService.submit(task );
        try {
            System.out.println( future.get());

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }


        executorService.shutdown();


    }
}
