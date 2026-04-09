package com.pluralsight;

public class VariableApp {
    public static void main(String[] args) {
        // It said declare them, but didn't mention initializing them.
        // Since the next step mentions initialization explicitly, we omit it here.
        // Step 1
        String favoriteColor;
        int programStartYear;
        char middleInitial;
        boolean havePets;
        String niceMessage;
        // Step 2
        int daysInWeek = 7;
        double priceCoffeeUSD = 4.99;
        char favoriteLetter = 'M';
        boolean isRaining = false;
        System.out.println("There are " + daysInWeek + " days in a week.");
        System.out.println("Coffee is $" + priceCoffeeUSD);
        System.out.println("My favorite letter is " + favoriteLetter + ".");
        if (isRaining) {
            System.out.println("It is raining.");
        } else {
            System.out.println("It is not raining.");
        }
        System.out.println("The answer is ");
    }
}
