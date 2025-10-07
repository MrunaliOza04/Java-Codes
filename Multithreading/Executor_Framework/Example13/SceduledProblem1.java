package Multithreading.Executor_Framework.Example13;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/*
Schedule a task to print “Run after 3 seconds”.
 */
public class SceduledProblem1 {
    public static void main(String[] args) {
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);

        scheduledExecutorService.schedule(() -> System.out.println("Hello Scheduler Bhaiiiiii"), 2,TimeUnit.SECONDS);
        scheduledExecutorService.schedule(() -> System.out.println("Hello Scheduler Bhaiiiiii"), 5,TimeUnit.SECONDS);


        scheduledExecutorService.shutdown();
    }
}
