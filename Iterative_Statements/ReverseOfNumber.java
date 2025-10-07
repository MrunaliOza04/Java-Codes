package Iterative_Statements;

import java.util.Scanner;

public class ReverseOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no.:-");

         int number = sc.nextInt();
         int reverse = 0;  // 6,67,675,6758,


        while(number>0) {

            int digit = number % 10; //857,85,8
            number/=10; // removes the ,last digit
            reverse = reverse * 10 + digit; // 6,67,675,6758,

        }
        System.out.println("the reversed no. is:-");
        System.out.println(reverse);

        }
    }

