package Exception_Handling;

import java.util.Scanner;

public class ExceptionHandlingEx2 {
    public static void main(String[] args) {
        //Multiple catch blocks
        //Write a program that takes an array of size 5 and prints the element at an index given by the user. Handle both
        // ArrayIndexOutOfBoundsException and InputMismatchException.
        int[] arr = {10,20,30,40,50};
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter the index:-");
            int index = sc.nextInt();
            System.out.println("Element:- " + arr[index]);
        }catch (IndexOutOfBoundsException e){
            System.out.println("Invalid index entered. Enter index b/t 0-4");
        }catch (java.util.InputMismatchException e){ //this exception is used- when we enter charaters rather than intergers
            System.out.println("Please enter valid index");
        }

    }
}
