package Obj_Oriented_programming.Polymorphism;
//Create a Bank class with method getInterestRate().
//Subclasses SBI, ICICI, and Axis should override it.
//Print interest rates using a single reference of type Bank.
class Bank {
    public void  getInterestRate(){
        System.out.println("Your Interest rate is : ");
    }
}

class SBI extends Bank{
    @Override
    public void getInterestRate(){
        System.out.println("SBI's Interest Rate Is 6%");
    }
}
class ICICI extends Bank{
    @Override
    public void getInterestRate(){
        System.out.println("ICICI's Interest Rate Is 9%");
    }
}
class Axis extends Bank{
    @Override
    public void getInterestRate(){
        System.out.println("Axis's Interest Rate Is 12%");
    }
}
public class MainBank{
    public static void main(String[] args) {
        Bank b;

        b =new SBI();
        b.getInterestRate();

        b =new ICICI();
        b.getInterestRate();

        b =new Axis();
        b.getInterestRate();
    }
}
