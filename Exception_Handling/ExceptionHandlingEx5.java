package Exception_Handling;
//Division with throws
//Write a method divide(int a, int b) that divides two numbers and declares throws ArithmeticException.
// Call it from main and handle the exception there.
import java.util.Scanner;

public class ExceptionHandlingEx5 {

    public static void main(String[] args) throws ArithmeticException {
        Scanner sc = new Scanner(System.in);
          try{   System.out.println("Enter 1st no.");
                 int  a = sc.nextInt();
                 System.out.println("Enter 2nd no.");
                 int  b = sc.nextInt();
                 System.out.println( divide(a,b));
        }
          catch (ArithmeticException e) {
                 System.out.println(e);
          }
    }
    public static int divide(int a,int b) throws ArithmeticException  {

        return a/b;

    }
}
