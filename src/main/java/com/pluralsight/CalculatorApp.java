package com.pluralsight;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
// create scanner to capture user input
        // user input
        Scanner myScanner = new Scanner(System.in);

        // ask/present user with a first question
        //Enter the first number:
        System.out.println("Enter the first number: ");

        //capture user response
        int firstNum = myScanner.nextInt();

        //ask second question
        // enter the second number :
        System.out.println("enter the second number");

        //capture user response
       int secondNum = myScanner.nextInt() ;
         // do the math multiply
        //print result

        //HERE IS WHERE THE MENU WOULD GO
/*
Possible calculations:
    (A)dd
    (S)ubtract
    (M)ultiply
    (D)ivide
    Please select an option: M
*/
        System.out.println("Possible Calculations:");
        System.out.println("\t(A)dd");
        System.out.println("\t(S)ubtract");
        System.out.println("\t(M)ultiply");
        System.out.println("\t(D)ivide");
        myScanner.nextLine();
        System.out.print("Please select an option: ");

        //store what action they chose from the menu
        String action = myScanner.nextLine();

        //do the math (in this case we will always multiply
        int result = firstNum * secondNum;

        //print the result
        System.out.println(firstNum + " * " + secondNum + " = " + result);

        // store what action they choose from the menu
    }
}
