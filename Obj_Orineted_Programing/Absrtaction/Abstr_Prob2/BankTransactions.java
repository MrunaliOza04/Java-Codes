package Obj_Orineted_Programing.Absrtaction.Abstr_Prob2;

//Create an abstract class BankAccount with:
//deposit(double amount) (concrete method)
//withdraw(double amount) (abstract method)
//getBalance() (concrete method)
//Subclasses:
//SavingsAccount (cannot withdraw beyond balance)
//CurrentAccount (allow overdraft up to some limit).
//👉 Test in main() by performing deposits/withdrawals.


public abstract class  BankTransactions {

    double balance;

    public double getAmount() {
        return balance;
    }

    public void setAmount(double amount) {
        this.balance = amount;
    }

    public abstract void withdraw(double amount); // abstract method (method without body)

    public void deposit(double amount){ // concrete method


        if (amount>0){
            balance += amount;
            System.out.println("Deposited amount : "+ amount);

        }else {
            System.out.println("Invalid amount entered " );
        }

    }
}
