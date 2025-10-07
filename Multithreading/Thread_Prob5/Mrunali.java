package Multithreading.Thread_Prob5;
//Thread Yield
//Create two threads that both print their name 10 times.
// Use yield() in one thread to give more chance to the other thread.
// Observe the difference in output.


public class Mrunali implements Runnable{
    @Override
    public void run(){
        for (int i = 1; i<=10; i++) {
            System.out.println(Thread.currentThread().getName() +" Thread " +i);

            if (Thread.currentThread().getName().equals("Oza")) {
                Thread.yield(); //It’s used to let other threads run
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Time Out :(");
            }
        }
    }



    public static void main(String[] args) {
        //Runnable object (task) tells the thread what to execute.
        Mrunali m = new Mrunali();                  //m contains the run() method
        Thread t1 = new Thread(m, "Mrunali"); // pass m to thread
        Thread t2 = new Thread(m, "Oza");   // optionally set name later


        t1.start();
        t2.start();
    }
}
