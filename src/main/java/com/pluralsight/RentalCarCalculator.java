package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double total = 0;
        double tollCost = 0.0;
        double gpscost = 0.0;
        double roadcost = 0.0;


        System.out.println("Whats the date today MM/DD/YY ");
        String date = scanner.nextLine();
        System.out.println("Today is " + date);

        System.out.println("How many days are you renting for ");
        double days = scanner.nextFloat();
        double daystotal = days * 29.99;
        System.out.println("You rented for " + days + " days");

        scanner.nextLine();


        System.out.println("Do you want an electronic toll tag at $3.95/day Y/N");
        String toll = scanner.nextLine();

        if (toll.equalsIgnoreCase("y")) {
            tollCost = 3.95 * days;
            System.out.println("Toll cost: $" + tollCost);
        } else if (toll.equalsIgnoreCase("n")) {
            System.out.println("Ok, no toll tag added.");
        } else {
            System.out.println("Invalid input. Please type Y or N.");
        }



        System.out.println("Do you want a GPS at $2.95/day Y/N");
        String gps = scanner.nextLine();

        if (gps.equalsIgnoreCase("y")) {
            gpscost = 2.95 * days;
            System.out.println("GPS cost: $" + gpscost);
        } else if (gps.equalsIgnoreCase("n")) {
            System.out.println("Ok, no GPS added.");
        } else {
            System.out.println("Invalid input. Please type Y or N.");
        }


        System.out.println("Do you want roadside assistance at $3.95/day Y/N");
        String road = scanner.nextLine();

        if (road.equalsIgnoreCase("y")) {
            roadcost = 3.95 * days;
            System.out.println("Roadside assistance cost: $" + roadcost);
        } else if (road.equalsIgnoreCase("n")) {
            System.out.println("Ok, no Roadside assistance added.");
        } else {
            System.out.println("Invalid input. Please type Y or N.");
        }

        System.out.println("How old are you");
        int age = scanner.nextInt();


        double ocost = gpscost + tollCost + roadcost;

        System.out.println("Car rental price is $" + daystotal);
        System.out.println("Options total cost is $" + ocost);

        total = daystotal + ocost;

        double uage = 0;

        if (age < 25){
            uage = total * 0.3;
            System.out.println("Underage driver surcharge cost is $" + uage);
        } else{
            System.out.println("Underage driver surcharge cost is $0 ");

        }



        System.out.println("Your total cost is $" + total);









    }
}
