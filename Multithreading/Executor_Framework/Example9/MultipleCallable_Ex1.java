package Multithreading.Executor_Framework.Example9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

/*
Multiple Callable Results
Submit 5 different Callables, each returning a different number.
Collect all results into a List<Integer> and print them.
 */
public class MultipleCallable_Ex1 {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Callable<Integer> task1 = new Callable<>() {
            @Override
            public Integer call() {
                return 10;
            }
        };
        Callable<Integer> task2 = new Callable<>() {
            @Override
            public Integer call() {
                return 20;
            }
        };
        Callable<Integer> task3 = new Callable<>() {
            @Override
            public Integer call() {
                return 30;
            }
        };
        Callable<Integer> task4 = new Callable<>() {
            @Override
            public Integer call() {
                return 40;
            }
        };
        Callable<Integer> task5 = new Callable<>() {
            @Override
            public Integer call() {
                return 50;
            }
        };

        MultipleCallable_Ex1 multipleCallableEx1  = new MultipleCallable_Ex1();
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        //Submit each one individually
        Future<Integer> f1 = executorService.submit(task1);
        Future<Integer> f2 = executorService.submit(task2);
        Future<Integer> f3 = executorService.submit(task3);
        Future<Integer> f4 = executorService.submit(task4);
        Future<Integer> f5 = executorService.submit(task5);

        // Collect results
        List<Integer> results = new ArrayList<>();
        results.add(f1.get());
        results.add(f2.get());
        results.add(f3.get());
        results.add(f4.get());
        results.add(f5.get());

        // Print results
        System.out.println(results);  // Output: [10, 20, 30, 40, 50]

        executorService.shutdown();







    }

}
