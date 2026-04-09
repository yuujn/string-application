package com.pluralsight;

public class Receipt {
    public static void main(String[] args) {
        String itemName = "Black Licorice";
        double itemPrice = 50_000.99;
        int quantity = 40;
        System.out.println("You bought " + quantity + " " + itemName + " for about $" + Math.round(quantity * itemPrice) + ".");
    }
}
