package Multithreading.Executor_Framework.Example13;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/*
Schedule a task to run every 2 seconds, and stop it after 10 seconds.
 */
public class ScheduledExample2 {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        scheduler.schedule(() -> System.out.println("Hello from Scheduler"), 3, TimeUnit.SECONDS);

        AtomicInteger count = new AtomicInteger(0);
        ScheduledFuture<?> repeatTask = scheduler.scheduleAtFixedRate(() -> {
            System.out.println("Hello from AStomic Integer ");
            if (count.incrementAndGet() >=10){
                scheduler.shutdown();
            }
        }, 0 , 2, TimeUnit.SECONDS);


    }
}
