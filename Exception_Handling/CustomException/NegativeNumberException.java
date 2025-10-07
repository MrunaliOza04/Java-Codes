package Exception_Handling.CustomException;
//Create a custom exception Exception_Handling.CustomException.NegativeNumberException.
// Write a program that calculates the square root of a number.
// If the number is negative, throw the exception.

import java.util.Scanner;

public class NegativeNumberException extends Exception{    // exception is created by extending exception class
    public NegativeNumberException(String message){
        super(message);
    }
}
class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter the No.:");
            int number = sc.nextInt();
            if (number < 0) {
                throw new NegativeNumberException("Enter Positive No.!");
            } else {
                System.out.println("Square of given no. is : " + (number * number));
            }
        } catch (NegativeNumberException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}