package Object_oriented_Programming.Encapsulation;
import java.util.Scanner;

//Create a class BankAccount with private fields:
//accountNumber (String)
//balance (double)
// Provide methods:
//deposit(double amount)//withdraw(double amount) (ensure balance doesn’t go negative)
//getBalance()
//Test it in main() by creating an object and performing operations.

public class MyBank {

        private long accountNo ;
        private double balance;



    private void deposite(double amount){

                if (amount>0){
                    balance += amount;
                    System.out.println("Deposited amount : "+ amount);

                }else {
                    System.out.println("Invalid amount entered " );
            }
        }


        private  void withdraw(double amount) {


                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    System.out.println("Amount withdrawn : "+ amount);
                    System.out.println("Transaction successfull :)");
                } else {
                    System.out.println("Insufficient Balance!");
                }

        }


        public long getAccountNo() {
            return accountNo;
        }

        public void setAccountNo(long number) {
            this.accountNo = accountNo;
        }

        public double getBalance() {
            return balance;
        }



        public static void  main(String[] args) {
            Scanner sc = new Scanner(System.in);
            MyBank myBank =new MyBank();
            System.out.println("Welcome to Mybank :)");

        // Details of account no.
             System.out.println("Enter Your Acoount no.:");
             long number = sc.nextLong();
             myBank.setAccountNo(number);


         // details for deposition of money
              System.out.println("Enter the amount to be deposited:");
              double depositeAmount = sc.nextDouble();
              myBank.deposite(depositeAmount);


        // details for withdrwing money
             System.out.println("Want to withdraw money? if so Press Yes/No");
             String str = sc.next();


            if (str.equalsIgnoreCase("Yes")) {
                System.out.println("Enter amount to withdraw : ");
                double amount = sc.nextDouble();
                myBank.withdraw(amount);
               System.out.println("Your account balance is : " + myBank.getBalance());
           }
            System.out.println();
            System.out.println("Thank You!, Please visit again:)");

          sc.close();;
        }

    }

