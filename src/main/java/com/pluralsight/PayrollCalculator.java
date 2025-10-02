package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);


        System.out.println("what is your name?");
        String name = myScanner.nextLine();

        System.out.println("how many hours did you work?:");
        int hoursWorked = myScanner.nextInt();


        System.out.println("how much do you make?");
        double pay = myScanner.nextDouble();

        double grosspay = hoursWorked * pay;

        System.out.println("\n Payroll Summary");
        System.out.println("\t employee name:" + name);
        System.out.println("\n Gross pay: $" + grosspay);

        myScanner.close();


    }
}
