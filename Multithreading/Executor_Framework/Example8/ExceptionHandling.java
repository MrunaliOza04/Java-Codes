package Multithreading.Executor_Framework.Example8;

import java.util.concurrent.*;

/*
Exception Handling
Create a Callable that throws an exception (e.g., divide by zero).
Submit it and try to get the result.
Handle the exception with try–catch and print "Exception caught".
 */
public class ExceptionHandling implements  Callable<Integer>
{
   @Override
    public Integer call(){
       int result = 10/0;
       return result;
   }

    public static void main(String[] args) {
        ExceptionHandling exp = new ExceptionHandling();
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        //Since submit returns a Future<Integer>, store it:
        // Submit and store the Future
        Future<Integer> future = executorService.submit(exp);
        try {
            System.out.println("The result is : "+ future.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
            // e.getCause() returns the original exception that happened inside the Callable.
            // Example: if the task does 10/0, the ArithmeticException is stored as the cause.
            // Future.get() throws ExecutionException, so we use e.getCause() to see the real reason of failure.

        } catch (ExecutionException e) {
            System.out.println("The task failed because of the exception : " + e.getCause());
        }
        executorService.shutdown();
    }
}
