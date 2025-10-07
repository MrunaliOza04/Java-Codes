package Multithreading.Thread_Prob6;
/*Thread Priority
Create three threads with priorities MAX_PRIORITY, NORM_PRIORITY, and MIN_PRIORITY.
 Each should print numbers in a loop.
See which one gets more CPU time.
 */

public class ThreadPriority implements Runnable{
    @Override
    public void run(){
        for (int i = 1; i<=4; i++){
            System.out.println(Thread.currentThread().getName() + "-" + i);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Time Out :(");
            }
        }

    }

    public static void main(String[] args) {
        ThreadPriority task = new ThreadPriority();
        Thread t1 = new Thread(task,"Mrunali");
        Thread t2 = new Thread(task,"Shirish");
        Thread t3= new Thread(task,"OZa");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
    }

}
