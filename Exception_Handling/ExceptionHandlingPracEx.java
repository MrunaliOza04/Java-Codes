package Exception_Handling;

import java.util.Scanner;

public class ExceptionHandlingPracEx {

    public static void main(String[] args) {

        //Write a program to divide two numbers entered by the user. If the denominator is 0, handle the exception and display "Division by zero not allowed".
        Scanner sc = new Scanner(System.in);
        System.out.println("enter two no.:-");
        int a =sc.nextInt();
        int b = sc.nextInt();


        try {
            int div = (a / b);
            System.out.println(div);
        }catch (ArithmeticException e){
        System.out.println(e);
        }
        //System.out.println(i);
    }
}
