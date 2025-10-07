package Exception_Handling.CustomException;

public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) { // contructor is made to pass the message from parent class(exception call) to the main method
        super(message); // this line print the message
    }
}

 class Voting {
    public static void main(String[] args) {
        int age = 6; // test with different values
        try {
            if (age < 18) {
                throw new InvalidAgeException("Not eligible to vote");
            } else {
                System.out.println("You can vote!"); // here in line  12 and 14 message is passed
            }
        } catch (InvalidAgeException e) { // in catch block we are showing our custom exception
            System.out.println("Exception: " + e.getMessage());
        }
    }
}


/*
------------------------------------------------------------------------------------------------------------------------

package Exception_Handling.CustomException;
// Exception_Handling.CustomException.InsufficientBalanceException.Bank Balance Exception
// Create a custom exception Exception_Handling.CustomException.InsufficientBalanceException.
// Write a program that withdraws money from a bank account. If withdrawal amount > balance, throw the exception.

import java.util.Scanner;

public class InsufficientBalanceException extends Exception{
    public  InsufficientBalanceException(String message){
        super(message);
    }

    static class Bank {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double balance = 15027.86;

            try {
                System.out.println("Enter The amount: ");
                int amount = sc.nextInt();
                if (amount > balance) {
                    throw new InsufficientBalanceException("Insufficient Balance :(");
                } else {
                    System.out.println("Tansaction Successfull :)");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println("Exception: " + e.getMessage());

            }
        }
    }


}


 */