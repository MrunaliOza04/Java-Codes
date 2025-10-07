package Multithreading.Executor_Framework.Example13;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/*
Fixed Delay Demo
Schedule a task to print "Hello with delay" every 2 seconds, but use scheduleWithFixedDelay instead of fixed rate.
 */
public class ScheduleWithFixedDelayDemo {

    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        long startTime  = System.currentTimeMillis();

        scheduler.scheduleWithFixedDelay(()-> {
            Long currentTime = System.currentTimeMillis();
            long elaspedTime= currentTime - startTime;
            System.out.println("Hello with Delay ;)");
            if (elaspedTime >=10000){
                scheduler.shutdown();
            }

        },2,2, TimeUnit.SECONDS);

    }
}
