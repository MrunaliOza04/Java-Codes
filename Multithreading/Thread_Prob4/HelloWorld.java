package Multithreading.Thread_Prob4;
//Thread Join
//Start two threads:
//Thread A prints “Hello” 5 times.
//Thread B prints “World” 5 times.
//Ensure that Thread B starts only after Thread A finishes.
//Hint: Use join().
public class HelloWorld extends Thread{
    public HelloWorld(String name){
        super(name);
    }
    @Override
    public void run(){
        for (int i = 1; i<=5; i++){
            System.out.println(Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        HelloWorld hello = new HelloWorld("Hello");
        HelloWorld world = new HelloWorld("World");
        hello.start();

        try {
            hello.join();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } world.start();
    }
}
