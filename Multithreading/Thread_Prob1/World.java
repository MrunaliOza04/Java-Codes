package Multithreading.Thread_Prob1;

public class World extends Thread{

    @Override
    public void run(){ // here run methoad is overridden because run methoad exits in thread class internally
        for (int i = 0; i<=100;i++){
            System.out.println("Multithreading.Thread_prob1.World");
        }
    }
}
