package Multithreading.Executor_Framework.Example12;

import java.util.concurrent.*;

/*
Create a Callable task that returns the square of a number.
Submit it using submit() and retrieve the result with Future.get().
 */
public class ExecuteVsSubmitDemo2 {


    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Callable task1= () -> {
            int square = 0;
            for (int i = 1; i<=10; i++){
                square = i*i;
                System.out.println("Square of the number "+ i + " is : " + square);
            }

            return square;
        };
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<Integer> future= executorService.submit(task1);
        System.out.println("The result is : " + future.get());
        executorService.shutdown();

    }

}
