package Multithreading.Executor_Framework.Example11;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
Executor Basics
Use an Executor to run a simple task that prints “Hello from Executor”.
Submit two different Runnable tasks to the same Executor and see how they execute.
 */
public class Executorsbasics {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.submit(() -> {
            System.out.println("Hello /from Executor "+ Thread.currentThread().getName());
        });
        Runnable task1 = () ->System.out.println("Hello from runnable TT " + Thread.currentThread().getName());
        Runnable task2 = () -> System.out.println("Hello Part 2 from runnable TT " + Thread.currentThread().getName());
        executorService.submit(task1);
        executorService.submit(task2);

        executorService.shutdown();
    }
}
