package Multithreading.Executor_Framework.Example5;


/*
Runnable with Future
Submit a Runnable that prints "Hello from Runnable" using submit().
Call .get() on the Future and see what it returns.
 */

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class RunableWithFuture{


    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Runnable runnable=() ->  System.out.println("Hello from Runnable :)");
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<?> future = executorService.submit(runnable);
        System.out.println(future.get() );
        executorService.shutdown();


    }
}
