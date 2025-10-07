package Obj_Orineted_Programing.Absrtaction.Abstr_Prob2;

import Exception_Handling.CustomException.InsufficientBalanceException;

public class SavingAccounts extends BankTransactions{
    double overDraftLimit;


    @Override
    public void withdraw(double amount){

            if (amount <= balance){
                balance -= amount;
                System.out.println("Transaction Successful :)");
            }

    }
}
