package Multithreading.Thread_Prob1;

public class HelloTheard {
    public static void main(String[] args) {



        // Here create instance of world class that extend thread class
        World world = new World();
        world.start(); //calls start method from extended thread class
        for (int i = 0; i <= 100; i++) {
            System.out.println("Hello");
        }
    }
}
