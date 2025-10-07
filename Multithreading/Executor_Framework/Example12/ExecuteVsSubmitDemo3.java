package Multithreading.Executor_Framework.Example12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

/*
Submit multiple Callable tasks using invokeAll() and collect all results.
 */
public class ExecuteVsSubmitDemo3 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        System.out.println("Here the Calculations are : ");
        int a =5;
        int b =7;
        Callable taask1 = () -> {
            int sum = a+b;
            System.out.println("Addition of given no. is :       "+ sum);
            Thread.sleep(1000);
            return sum;
        };
        Callable taask2 = () -> {
            int substraction = a-b;
            System.out.println("substraction of given no. is :  "+ substraction);
            Thread.sleep(1000);
            return substraction;
        };
        Callable taask3 = () -> {
            int multi = a*b;
            System.out.println("Multiplication of given no. is : "+ multi);
            Thread.sleep(1000);
            return multi;
        };
        Callable taask4 = () -> {
            int div = a/b;
            System.out.println("Division of given no. is :       "+ div);
            Thread.sleep(1000);
            return div;

        };


        List<Callable<Integer>> tasks = Arrays.asList(taask1,taask2,taask3,taask4);

        ExecutorService executorService = Executors.newFixedThreadPool(1);

        List<Future<Integer>> futures = executorService.invokeAll(tasks);

        List<Integer> results = new ArrayList<>();
        for (Future<Integer> future : futures){
            results.add(future.get());
        }
        System.out.println();
        System.out.println("Final result: "+ results);
        executorService.shutdown();




    }
}
