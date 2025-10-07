package Multithreading.Executor_Framework.Example13;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/*
Multiple Delayed Tasks
Schedule 3 tasks:
Task A → run after 2 seconds
Task B → run after 4 seconds
Task C → run after 6 seconds
 */
public class MultipleDelayedTasks {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        AtomicInteger count = new AtomicInteger(0);
                ScheduledFuture<?> repeatTask = scheduler.scheduleAtFixedRate(()-> {
            System.out.println("Task 1 running ");
            if (count.incrementAndGet() >=20){
                scheduler.shutdown();
            }
        },0,2, TimeUnit.SECONDS);
        ScheduledFuture<?> repeatTask2 = scheduler.scheduleAtFixedRate(()-> {
            System.out.println("Task 2  running ");
            if (count.incrementAndGet() >=20){
                scheduler.shutdown();
            }
        },2,4, TimeUnit.SECONDS);
        ScheduledFuture<?> repeatTask3 = scheduler.scheduleAtFixedRate(()-> {
            System.out.println("Task 3  running ");
            if (count.incrementAndGet() >=20){
                scheduler.shutdown();
            }
        },4,6, TimeUnit.SECONDS);
    }
}
