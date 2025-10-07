package Multithreading.Thread_Prob7;
/* Daemon Threads
Create one normal thread that prints numbers for 5 seconds, and a daemon thread that prints “Daemon running…”.
Check what happens when the main thread ends.
*/
public class DaemonEx1 implements Runnable {
    @Override
    public void run(){
        for (int i = 1; i<=5; i++){
            System.out.println(Thread.currentThread().getName() +" "+ i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Time out :( ");
            }
        }
    }

    public static void main(String[] args) {
        DaemonEx1 d = new DaemonEx1();
        Thread normalThread = new Thread( d,"Normal Thread");
        Thread deamonThread = new Thread(d,"Deamon Thread is running");

        normalThread.start();
        deamonThread.setDaemon(true);
        deamonThread.start();



}
}
