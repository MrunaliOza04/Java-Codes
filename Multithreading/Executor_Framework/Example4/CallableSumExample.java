package Multithreading.Executor_Framework.Example4;

import java.util.concurrent.*;

/*
4. Callable + Future Write a Callable<Integer> that returns the sum of numbers from 1 to 10.
Submit it to an executor and use Future.get() to print the result.
 */
public class CallableSumExample implements Callable<Integer> {
    @Override
    public Integer call(){

        int sum = 0;

        for (int i =1; i<=10; i++){
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CallableSumExample callableTask = new CallableSumExample();
        ExecutorService executorService = Executors.newSingleThreadExecutor();
       // executorService.submit(callableTask);
        //Since submit returns a Future<Integer>, store it:
        Future<Integer> future = executorService.submit(callableTask);
        System.out.println("Calculating the Sum ....");
        Thread.sleep(1000);// here no try /  catch because of method thrown exception in methid signature
     //   int result =   future.get();
        System.out.println("The sum of the no. 1 to 10 is : " + future.get());
        executorService.shutdown();


    }
}
