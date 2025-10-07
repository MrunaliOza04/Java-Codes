package Obj_Orineted_Programing.Absrtaction.Abstr_Prob2;

import java.util.Scanner;

public class MainBank {
    public static void main(String[] args) {
        BankTransactions bT;


        Scanner sc = new Scanner(System.in);

        // introduction from bank & asking user what kinda activity to be performed
        System.out.println("Welcome to the Oza bank :)");
        System.out.println("Please choose a transaction:");
        System.out.println("1. Deposit money");
        System.out.println("2. Withdraw money");
        String transactionType = sc.nextLine();

        // here asking user its account tyoe
        if (transactionType.equalsIgnoreCase("deposit money") || transactionType.equalsIgnoreCase("Withdraw money")){
            System.out.println("Savings Account ");
            System.out.println("Current Account ");
        }

        // here asking user which tpe of account to be used to perform operation
           String accountTpye = sc.nextLine();

        // for deposite money from saving\current acc
        if (transactionType.equalsIgnoreCase("deposit money"))  {
           if (accountTpye.equalsIgnoreCase("Savings Account")) {
              System.out.println("Enter the amount to be deposited: ");
              double depositAmount = sc.nextDouble();
              bT = new SavingAccounts();
              bT.deposit(depositAmount);
           } else if (accountTpye.equalsIgnoreCase("Current Account")) {
               bT = new CurrentAccount(5000);
               System.out.println("Enter the amount to be deposite");
               double depositAmount2 = sc.nextDouble();
               bT.deposit(depositAmount2);
          }
        }

        // here for withdrawing money from saving/ current acc
        if (transactionType.equalsIgnoreCase("Withdraw money")) {
            if (accountTpye.equalsIgnoreCase("Savings Account")) {
                System.out.println("Enter the amount to be Withdrawn: ");
                double withdrawAmount = sc.nextDouble();
                bT = new SavingAccounts();
                bT.withdraw(withdrawAmount);
            } else  if (accountTpye.equalsIgnoreCase("Current Account")) {
                bT = new CurrentAccount(5000);
                System.out.println("Enter the amount to be Withdrawn:");
                double withdrawAmount2 = sc.nextDouble();
                bT.withdraw(withdrawAmount2);
            }
        }
        sc.close();;

    }
}
