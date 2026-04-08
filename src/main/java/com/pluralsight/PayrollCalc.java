package com.pluralsight;

import java.util.Scanner;

public class PayrollCalc {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scan.nextLine();

        System.out.print("Enter your hours worked: ");
        float hours = scan.nextFloat();

        System.out.print("Enter your pay rate: ");
        float payRate = scan.nextFloat();

        float totalPay = hours * payRate;

        System.out.println("Hello " + name + ", your gross pay is: $" + totalPay);
    }
}
