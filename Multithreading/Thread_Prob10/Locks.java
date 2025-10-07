package Multithreading.Thread_Prob10;

import java.util.concurrent.locks.ReentrantLock;

/*
Locks
Create a program where two threads try to print even and odd numbers alternatively (like 1, 2, 3, 4...).
Use ReentrantLock to handle synchronization.
 */
public class Locks {
    ReentrantLock l = new ReentrantLock();
    int num = 1;

    public void odd()  {

        while (num<=9){

            l.lock();

            try {

                if (num % 2 != 0 ) {
                    System.out.println(Thread.currentThread().getName() + " " + num);
                    num++;

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }finally {
                l.unlock() ;
            }
        }
    }
    public void even()  {

        while (num<=10){

            l.lock();

            try {

                if (num % 2 == 0 ){
                    System.out.println(Thread.currentThread().getName() +" "+num);
                    num++;

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }finally {

                l.unlock();

            }

        }
        System.out.println();
        System.out.println("GHE.....ZALA EKDACH!!!!!!");

    }

    public static void main(String[] args) {
        Locks locks = new Locks();
        Thread odd = new Thread(() -> locks.odd() , "Odd  -");
        Thread even = new Thread(() -> locks.even() , "Even -");

        odd.start();
        even.start();
    }
}
