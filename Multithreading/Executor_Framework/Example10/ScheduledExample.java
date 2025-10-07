package Multithreading.Executor_Framework.Example10;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/*
ScheduledExecutorService
Use ScheduledExecutorService.
Schedule a task that prints "Hello after 3 seconds" with a delay.
Also schedule one task that runs every 2 seconds for 5 times.
 */
public class ScheduledExample {

    public static void main(String[] args) {
        //This is the interface used to schedule tasks.
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        /*
        scheduler.schedule(...) → runs a task once after a delay.
        () -> System.out.println("Hello after 3 seconds") → the task itself, prints a message.
        3 → the delay before running the task.
        TimeUnit.SECONDS → the unit of the delay (3 seconds here).
        In simple words: “Wait 3 seconds, then print: ‘Hello after 3 seconds’.”
         */

        scheduler.schedule(() -> System.out.println("Hello after 3 seconds"), 2, TimeUnit.SECONDS);


        /*
        AtomicInteger count = new AtomicInteger(0);
        Keeps track of how many times the task has run.
        AtomicInteger is thread-safe, useful when multiple threads might access it.
        scheduler.scheduleAtFixedRate(...) → run a task repeatedly at a fixed rate.
         */

        // Task 2: Run every 2 seconds, 5 times
        AtomicInteger count = new AtomicInteger(0);
        ScheduledFuture<?> repeatingTask = scheduler.scheduleAtFixedRate(() -> {
            System.out.println("hie");
            if (count.incrementAndGet() >= 10) {  // Stop after 5 executions
                scheduler.shutdown();
            }
        }, 0, 1, TimeUnit.SECONDS);

    }
}