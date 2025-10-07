package Multithreading.Thread_Prob3;
//Thread Sleep
//Create a thread that prints numbers from 1 to 5 with a delay of 1 second between each number.
//Hint: Use Thread.sleep().
public class PrintNumbers extends Thread{
    @Override
    public void run(){
        for (int i = 1; i<=5; i++){
            System.out.println("Number : " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        PrintNumbers printNumbers=new PrintNumbers();
        printNumbers.start();
    }
}
