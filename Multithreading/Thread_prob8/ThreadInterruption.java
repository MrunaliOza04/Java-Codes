package Multithreading.Thread_prob8;
//Interrupt
//Start a thread that prints numbers continuously.
// Interrupt it from the main thread after 2 seconds so that it stops printing.
//Hint: Use isInterrupted() or InterruptedException.
public class ThreadInterruption implements Runnable{
    @Override
    public void run(){
        for (int i =1; i<=10; i++){
            System.out.println(Thread.currentThread().getName() + " "+i);

            // After printing each number, worker thread sleeps for 10 sec
            // This simulates "long running work"
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                // If main thread interrupts while this thread is sleeping,
                // control comes here
                System.out.println("Thread was Inturpted while sleeping");
                break;
                // stop the loop immediately
            }
        }
    }
    public static void main(String[] args) {
        ThreadInterruption threadInterruption = new ThreadInterruption();
        Thread workerThread = new Thread(threadInterruption, "Mythread");  // Create worker thread
        workerThread.start();   // Start worker thread

        // Main thread goes to sleep for 1 second
        // Meanwhile, worker prints "Mythread 1" and then goes to sleep(10000)
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.out.println("Thread was Interupted");
        }
        // After 1 second, main thread wakes up and interrupts worker
        workerThread.interrupt();
    }
}
