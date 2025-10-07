package Obj_Orineted_Programing.Absrtaction.Abstr_Prob2;

import Exception_Handling.CustomException.InsufficientBalanceException;

public class CurrentAccount extends BankTransactions{

    private double overDraftLimit;
     public CurrentAccount(double overDraftLimit){
         this.overDraftLimit=overDraftLimit;
     }
    @Override
    public void withdraw(double amount){

        if (amount <= balance + overDraftLimit){
            balance -= amount;
            System.out.println("Transaction Successful :)");
        }


    }
}
