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
public class MultipleCallable_Ex2 {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // Create 5 different Callables
        Callable<Integer> task1 = () -> 10;
        Callable<Integer> task2 = () -> 20;
        Callable<Integer> task3 = () -> 30;
        Callable<Integer> task4 = () -> 40;
        Callable<Integer> task5 = () -> 50;
         /*
         Imagine this situation:

         You are a teacher.
         You have 5 math problems (tasks).
         You also have 5 students (threads in the thread pool).
          */

        //You write down the 5 math problems on paper and put them in a list.

        // Put tasks in a list
        List<Callable<Integer>> tasks = Arrays.asList(task1, task2, task3, task4, task5);


        /*
        You call 5 students into the classroom.
        Each student = 1 thread.
        They are ready to solve problems.
         */

        // Create ExecutorService
        ExecutorService executorService = Executors.newFixedThreadPool(5);


        /*
        You hand out all 5 problems at once, one to each student.
        Each student starts solving their problem.
        When a student is done, they keep the answer in a sealed envelope (this envelope = Future).
         */

        // Submit all tasks at once using invokeAll()
        List<Future<Integer>> futures = executorService.invokeAll(tasks);


        /*
        Now you go to each student one by one and open the envelope (future.get()) to see their answer.
        Student 1: 10
        Student 2: 20
        Student 3: 30 … and so on.
        You collect all answers in a notebook (the results list).
         */

        // Collect results
        List<Integer> results = new ArrayList<>();
        for (Future<Integer> future : futures) {
            results.add(future.get());
        }

        // Print results
        System.out.println(results);  // Output: [10, 20, 30, 40, 50]

        executorService.shutdown();




    }

}
