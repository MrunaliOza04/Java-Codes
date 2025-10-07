package Obj_Oriented_programming.Polymorphism;
//Create a class Calculator with overloaded methods add(int a, int b) and add(double a, double b).
//Show how compile-time polymorphism works.
//COMPILE-TIME POLYMORPHISM(METHOd OVERLOAD)
public class Calculator {

    public static void add(int a ,int b){
        System.out.println("Addition of the no. are: "+ (a+b));
    }

    public static void add(double a ,double b){
        System.out.println("Addition of the no. are: "+ (a+b));
    }

    public static void main(String[] args) {
        add(5,10);
        add(5.10 , 46.2);
    }
}


