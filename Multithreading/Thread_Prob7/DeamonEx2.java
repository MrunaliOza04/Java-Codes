package Multithreading.Thread_Prob7;
//same as ex1
 public class DeamonEx2  {
    public static void main(String[] args) {

         Thread normalThread = new Thread(() ->{

             for (int i =0; i<=5; i++){
            System.out.println("Normal Thread "+ i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Time Out :(");
            }
        }
         });

        Thread deamonThread = new Thread(() ->{

            for (int i =1; i<=10; i++){
            System.out.println("Deamon Thread is running..."+ i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Time Out :(");
            }
        }
    });/*
    ---------------------OR-----------------------                  |---------------------NOTE--------------------------
        // Daemon thread (background thread)                        |()-> { ... } is a lambda expression.
           Thread daemonThread = new Thread(() -> {                 |In this case, Java knows Thread needs a Runnable.
             while (true) {                                         |So the lambda automatically becomes a Runnable implementation.
                System.out.println("Daemon running...");            |
                try {                                               |
                    Thread.sleep(500); // print every 0.5 seconds   |
                } catch (InterruptedException e) {                  |
                    e.printStackTrace();                            |
                }
            }
        });
     */
        deamonThread.setDaemon(true);
        normalThread.start();
     deamonThread.start();
}

}



