package com.control_statements;

import java.util.Scanner;

public class Restaurent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String option;
        int price = 0;
        int quantity;
        int subtotal = 0;
        int total = 0;
        double gst;
        double discount = 0;
        double grandTotal;

        do {

            System.out.println("\n========== HOTEL MENU ==========");
            System.out.println("1. Veg Items");
            System.out.println("2. Non-Veg Items");
            System.out.print("Enter your category: ");
            String catg = sc.next().toLowerCase();

            switch (catg) {

                case "veg" -> {

                    System.out.println("\n===== VEG MENU =====");
                    System.out.println("1. Veg Biryani      : 300 rupees");
                    System.out.println("2. Paneer Biryani   : 350 rupees");
                    System.out.println("3. Mushroom Biryani : 320 rupees");
                    System.out.println("4. Veg Fried Rice   : 250 rupees");
                    System.out.println("5. Gobi Manchurian  : 200 rupees");

                    System.out.print("Select Veg Item: ");
                    int vegChoice = sc.nextInt();

                    switch (vegChoice) {

                        case 1 -> {
                            price = 300;
                            System.out.println("You selected Veg Biryani");
                            
                        }

                        case 2 -> {
                            price = 350;
                            System.out.println("You selected Paneer Biryani");
                        }

                        case 3 -> {
                            price = 320;
                            System.out.println("You selected Mushroom Biryani");
                        }

                        case 4 -> {
                            price = 250;
                            System.out.println("You selected Veg Fried Rice");
                        }

                        case 5 -> {
                            price = 200;
                            System.out.println("You selected Gobi Manchurian");
                        }

                        default -> {
                            price = 0;
                            System.out.println("Invalid Veg Item");
                        }
                        
                    }
                    if (price > 0) {
                        System.out.print("Enter Quantity: ");
                        quantity = sc.nextInt();

                        subtotal = price * quantity;
                        total += subtotal;

                        System.out.println("Item Price : " + price + " rupees");
                        System.out.println("Subtotal : " + subtotal + " rupees");
                        System.out.println("Current Total : " + total + " rupees");
                    }
                }

                case "nonveg" -> {

                    System.out.println("\n===== NON-VEG MENU =====");
                    System.out.println("1. Chicken Biryani    : 350 rupees");
                    System.out.println("2. Mutton Biryani     : 450 rupees");
                    System.out.println("3. Prawns Biryani     : 500 rupees");
                    System.out.println("4. Chicken Fried Rice : 300 rupees");
                    System.out.println("5. Fish Fry           : 400 rupees");

                    System.out.print("Select Non-Veg Item: ");
                    int nonVegChoice = sc.nextInt();

                    switch (nonVegChoice) {

                        case 1 -> {
                            price = 350;
                            System.out.println("You selected Chicken Biryani");
                        }

                        case 2 -> {
                            price = 450;
                            System.out.println("You selected Mutton Biryani");
                        }

                        case 3 -> {
                            price = 500;
                            System.out.println("You selected Prawns Biryani");
                        }

                        case 4 -> {
                            price = 300;
                            System.out.println("You selected Chicken Fried Rice");
                        }

                        case 5 -> {
                            price = 400;
                            System.out.println("You selected Fish Fry");
                        }

                        default -> {
                            price = 0;
                            System.out.println("Invalid Non-Veg Item");
                        }
                    }
                    System.out.print("Enter Quantity: ");
                    quantity = sc.nextInt();

                    subtotal = price * quantity;
                    total += subtotal;

                    System.out.println("Item Price : " + price + " rupees");
                    System.out.println("subtotal : " + subtotal + " rupees");
                    System.out.println("Current Total : " + total + " rupees");
                }
                

                default -> {
                    price = 0;
                    System.out.println("Invalid Category");
                }
                
            }
            
     
            System.out.print("\nDo you want to order more? (y/n): ");
            option = sc.next();

        } while (option.equalsIgnoreCase("y"));
        //Discount
        if(total>=1000) {
        	discount = total * 0.10;
        }
        // GST
        gst = (total - discount) * 0.05;
     // Grand Total
     		grandTotal = total - discount + gst;
     		System.out.println("\n========== PAYMENT ==========");
    		System.out.println("1. Cash");
    		System.out.println("2. UPI");
    		System.out.println("3. Card");
    		System.out.print("Choose Payment Method: ");

    		int payment = sc.nextInt();

    		switch (payment) {

    		case 1 -> System.out.println("Payment Successful through Cash");
    		case 2 -> System.out.println("Payment Successful through UPI");
    		case 3 -> System.out.println("Payment Successful through Card");
    		default -> System.out.println("Invalid Payment Method");
    		}

    		System.out.println("\n========== FINAL BILL ==========");
    		System.out.println("Total Amount : " + total + " rupees");
    		System.out.println("Discount (10%) : " + discount + " rupees");
    		System.out.println("GST (5%) : " + gst + " rupees");
    		System.out.println("--------------------------------");
    		System.out.println("Grand Total : " + grandTotal + " rupees");
    		System.out.println("Thank You! Visit Again.");

    		sc.close();
    	}
    }

        