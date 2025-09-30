package com.pluralsight;

import java.util.Scanner;

public class RentalApp {
    public static void main(String[] args) {


        Scanner myScanner = new Scanner(System.in);
        System.out.print("how many days you want to rent?:");
        int numDays = myScanner.nextInt();

        System.out.println("the pick up day?");
        String pickUp = myScanner.nextLine();
        myScanner.nextLine();

        System.out.println("what is your age?");
        int age = myScanner.nextInt();

        String pickUpDate = myScanner.nextLine();

        double carRent = 29.99 * numDays;


        System.out.println("whether you want an electronic toll tag at $3.95/day");
        System.out.println("yes/no:");
        String tollTag = myScanner.nextLine();

        System.out.println("whether you want a GPS at $2.95");
        System.out.println("yes/no:");
        String gpsItem = myScanner.nextLine();

        System.out.println("whether you want road assistance at $3.95/day");
        System.out.println("yes/no:");
        String roadAssist = myScanner.nextLine();

        double extraCost = 0;

        if (tollTag.equalsIgnoreCase("yes")) {
            extraCost += 3.95;
        }
        if (gpsItem.equalsIgnoreCase("yes")) {
            extraCost += 2.95;
        }
        if (roadAssist.equalsIgnoreCase("yes")) {
            extraCost += 3.95;
        }
        extraCost *= numDays;

        double subTotal = carRent + extraCost;

        double surcharge = 0;
        if (age < 25) {
            surcharge = subTotal * .3;
        }

        double total = subTotal + surcharge;

        double totalRent = carRent + extraCost;
        displayTotals(carRent, extraCost, surcharge, total);
    }

    //method to display the totals
    public static void displayTotals(double carRent, double extraCost, double surcharge, double total) {

        System.out.printf("Base Rental Cost $%.2f%n", carRent);
        System.out.printf("Extra Cost $%.2f%n", extraCost);
        System.out.printf("Underage surcharge $%.2f%n", surcharge);
        System.out.printf("Total Cost $%.2f", total);

    }
}










        //System.out.println("whether you want a GPS at $2.95");
        //System.out.println("yes/no:");


        //String pickUp = myScanner.nextLine();
       // String gpsItem = myScanner.nextLine();
        //if (double(gpsItem.equalsIgnoreCase("(yes""))){
            //carRent +=(carRent + 3.95;














