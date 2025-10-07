package Multithreading.Executor_Framework.Example13;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;



/*
Schedule two tasks:
One prints "Ping" every 2 seconds.
Another prints "Pong" every 4 seconds.
Run both together for 15 seconds.
 */
public class ScheduledExample3 {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(3);
        long startTime = System.currentTimeMillis();
        scheduler.scheduleAtFixedRate(()-> {
            long currentTime = System.currentTimeMillis();
            long elapsedTime =  currentTime - startTime;
            System.out.println("Inky");
            System.out.println("Pinky");
            System.out.println("Ponky");
            if (elapsedTime >= 15000){
                scheduler.shutdown();
            }
        },0,2, TimeUnit.SECONDS);

        scheduler.scheduleAtFixedRate(()-> {
            long currentTime = System.currentTimeMillis();
            long elapsedTime =  currentTime - startTime;
            System.out.println("Ponky");
            if (elapsedTime >= 15000){
                scheduler.shutdown();
            }
        },0,4, TimeUnit.SECONDS);

        scheduler.scheduleAtFixedRate(()-> {
            long currentTime = System.currentTimeMillis();
            long elapsedTime =  currentTime - startTime;
            System.out.println("Ponky");
            if (elapsedTime >= 15000){
                scheduler.shutdown();
            }
        },0,6, TimeUnit.SECONDS);

    }
}
