package Multithreading.Thread_Prob2;
//Thread Lifecycle
//Write a program that creates two threads. Print the thread’s state at different points (before starting, after starting, after finishing).
//Hint: Use getState().
public class MyThread extends Thread {

    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println(getName() + " is running, step " + i);
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }


        public static void main (String[]args){


            MyThread t1 = new MyThread("Thread One");
            MyThread t2 = new MyThread("Thread Two");

            System.out.println("The state of " + t1.getName() + " is: " + t1.getState());
            System.out.println("The state of " + t2.getName() + " is: " + t1.getState());
            t1.start();
            t2.start();
            System.out.println("The state of " + t1.getName() + " is: " + t1.getState());
            System.out.println("The state of " + t2.getName() + " is: " + t2.getState());
            try {
                t1.join();
                t2.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }


            System.out.println("The state of " + t1.getName() + " is: " + t1.getState());
            System.out.println("The state of " + t2.getName() + " is: " + t2.getState());
        }
    }

