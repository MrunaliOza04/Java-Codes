package Selection_Statement;

import java.util.Scanner;

public class CalculatorUsingSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.println("Enter First No.");
            int a = sc.nextInt();
            System.out.println("Enter Second No.");
            int b = sc.nextInt();
            System.out.println("Enter the operation u want to perform :- +,-,*,/");
            String op = sc.next();
            char operator = op.charAt(0);


            try {
                switch (operator) {
                    case '+' -> System.out.println(" Addition Of Two Number : " + (a + b));
                    case '-' -> System.out.println(" Substraction Of Two Number : " + (a - b));
                    case '*' -> System.out.println(" Multiplication Of Two Number : " + (a * b));

                    case '/' -> System.out.println("Division Of Two Number : " + (a / b));
                    default -> {
                        System.out.println("Invalid Operator!?");
                    }


                }
            } catch (ArithmeticException e) {
                System.out.println("Invalid Operation! :(");

            }
            sc.close();
        }
    }


