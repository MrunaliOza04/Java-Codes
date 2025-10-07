package Selection_Statement;

import java.util.Scanner;

public class Calculator_ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter No.s:-");
        System.out.println("Enter First No.");
        int a = sc.nextInt();
        System.out.println("Enter Second No.");
        int b = sc.nextInt();
        System.out.println(" Enter the operation u want to perform :- +,-,*,/");
        String op = sc.next();
        char operator =  op.charAt(0);



        if (operator== '+'){
            System.out.println(" Addition Of Two Number : " + (a+b));
        } else if (operator=='-') {
            System.out.println(" Substraction Of Two Number : " + (a-b));
        }else if (operator== '*'){
            System.out.println(" Multiplication Of Two Number : " + (a*b));
        } else if (operator== '/') {
            System.out.println(" Division Of Two Number : " + (a/b));
        }else {
            System.out.println("Invalid operator!");
        }
    }
}
