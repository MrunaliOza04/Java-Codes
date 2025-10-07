package Exception_Handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHandlingEx3 {
    public static void main(String[] args) {
        //Write a program that reads a number from the user and prints its square.
        // Ensure that a message "Program finished" is always printed using finally.
        Scanner sc =  new Scanner(System.in);


        try {
            System.out.println("Enter the no. :- ");
            int a = sc.nextInt();
            int square = a*a;
            System.out.println("Square of given no. is : " + square );
        }catch (InputMismatchException e){
            System.out.println("Enter valid Integer!");
        }finally {
            System.out.println("Program Finished :)");
        }
    }
}
