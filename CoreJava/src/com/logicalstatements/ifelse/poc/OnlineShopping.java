package com.logicalstatements.ifelse.poc;

import java.util.Scanner;

/*Step 1: Customer login
- Ask whether the customer is registered.
- If registered, ask for login verification.
- If login is successful, proceed.
- Otherwise, display login failure.
Step 2: Product selection
Ask the customer to select a category:
- Electronics
- Fashion
- Home Appliances
If Electronics is selected:
- Mobile
- Laptop
- Headphones
If Fashion is selected:
- Shirts
- Jeans
- Shoes
If Home Appliances is selected:
- Refrigerator
- Washing Machine
- Television
Step 3: Product availability
Check:
- Product stock must be greater than zero.
- Product price must be within the customer's budget.
- If either condition fails, display the appropriate message.
Step 4: Discount eligibility
Ask the customer whether they have a coupon.

If yes:
- Coupon code SAVE10 → 10% discount.
- Coupon code SAVE20 → 20% discount.
- Coupon code FESTIVE30 → 30% discount.
- Otherwise → Invalid coupon.
If no coupon is available, proceed without a discount.
Step 5: Delivery selection
Ask the customer to select a delivery option:
- Standard delivery – Free
- Express delivery – ₹100
- Same-day delivery – ₹200
Check whether the selected delivery option is available.
Step 6: Payment method
Ask the customer to select:
- UPI
- Debit Card
- Credit Card
- Cash on Delivery
Additional conditions:
- UPI: Check whether UPI payment is successful.
- Debit Card: Check sufficient balance.
- Credit Card: Check credit limit.
- Cash on Delivery: Allow only if order amount is below ₹10,000.
Step 7: Final order confirmation
If all conditions are satisfied, display:
========== ORDER CONFIRMED ==========

Product       : Laptop
Product Price : 50000
Discount      : 5000
Delivery      : 100
Final Amount  : 45100
Payment       : UPI

Your order has been placed successfully!

=====================================*/

import java.util.Scanner;

public class OnlineShopping {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Are you registered? (true/false)");
        boolean registered = sc.nextBoolean();

        if (registered) {

            System.out.println("Enter username:");
            String name = sc.next();

            System.out.println("Enter password:");
            String pass = sc.next();

            if (name.equals("Sowmya") && pass.equals("12345")) {

                System.out.println("Welcome " + name);

                System.out.println("Select Category:");
                System.out.println("Electronics / Fashion / HomeAppliances");

                String cat = sc.next();

                String product = "";
                double price = 0;
                int stock = 0;
                boolean available = false;

                if (cat.equalsIgnoreCase("Electronics")) {

                    System.out.println("Mobile / Laptop / Headphones");
                    product = sc.next();

                    if (product.equalsIgnoreCase("Mobile")) {
                        price = 20000;
                        stock = 5;
                        available = true;
                    } else if (product.equalsIgnoreCase("Laptop")) {
                        price = 50000;
                        stock = 3;
                        available = true;
                    } else if (product.equalsIgnoreCase("Headphones")) {
                        price = 2000;
                        stock = 10;
                        available = true;
                    }

                } else if (cat.equalsIgnoreCase("Fashion")) {

                    System.out.println("Shirts / Jeans / Shoes");
                    product = sc.next();

                    if (product.equalsIgnoreCase("Shirts")) {
                        price = 1000;
                        stock = 8;
                        available = true;
                    } else if (product.equalsIgnoreCase("Jeans")) {
                        price = 1500;
                        stock = 7;
                        available = true;
                    } else if (product.equalsIgnoreCase("Shoes")) {
                        price = 2500;
                        stock = 6;
                        available = true;
                    }

                } else if (cat.equalsIgnoreCase("HomeAppliances")) {

                    System.out.println("Refrigerator / Television / WashingMachine");
                    product = sc.next();

                    if (product.equalsIgnoreCase("Refrigerator")) {
                        price = 30000;
                        stock = 4;
                        available = true;
                    } else if (product.equalsIgnoreCase("Television")) {
                        price = 25000;
                        stock = 5;
                        available = true;
                    } else if (product.equalsIgnoreCase("WashingMachine")) {
                        price = 20000;
                        stock = 2;
                        available = true;
                    }

                } else {
                    System.out.println("Invalid category!");
                }

                if (available) {

                    System.out.println("Product selected: " + product);

                    if (stock > 0) {

                        System.out.println("Enter your budget:");
                        double budget = sc.nextDouble();

                        if (budget >= price) {

                            System.out.println("Product available!");

                            System.out.println("Do you have coupon? (true/false)");
                            boolean hasCoupon = sc.nextBoolean();

                            double discountPercent = 0;

                            if (hasCoupon) {

                                System.out.println("Enter coupon code:");
                                String coupon = sc.next();

                                if (coupon.equalsIgnoreCase("SAVE10")) {
                                    discountPercent = 10;
                                } else if (coupon.equalsIgnoreCase("SAVE20")) {
                                    discountPercent = 20;
                                } else if (coupon.equalsIgnoreCase("FESTIVE30")) {
                                    discountPercent = 30;
                                } else {
                                    System.out.println("Invalid coupon. No discount applied.");
                                }

                            }

                            double discount = price * discountPercent / 100;
                            double amount = price - discount;

                            System.out.println("Select delivery:");
                            System.out.println("Standard / Express / SameDay");

                            String delivery = sc.next();
                            double deliveryCharge = 0;
                            boolean validDelivery = true;

                            if (delivery.equalsIgnoreCase("Standard")) {
                                deliveryCharge = 0;
                            } else if (delivery.equalsIgnoreCase("Express")) {
                                deliveryCharge = 100;
                            } else if (delivery.equalsIgnoreCase("SameDay")) {
                                deliveryCharge = 200;
                            } else {
                                validDelivery = false;
                                System.out.println("Invalid delivery option!");
                            }

                            if (validDelivery) {

                                double finalAmount = amount + deliveryCharge;

                                System.out.println("Select payment method:");
                                System.out.println("UPI / DebitCard / CreditCard / COD");

                                String payment = sc.next();
                                boolean paymentSuccess = false;

                                if (payment.equalsIgnoreCase("UPI")) {

                                    System.out.println("UPI payment successful? (true/false)");
                                    paymentSuccess = sc.nextBoolean();

                                } else if (payment.equalsIgnoreCase("DebitCard")) {

                                    System.out.println("Enter available balance:");
                                    double balance = sc.nextDouble();

                                    if (balance >= finalAmount) {
                                        paymentSuccess = true;
                                    } else {
                                        System.out.println("Insufficient balance!");
                                    }

                                } else if (payment.equalsIgnoreCase("CreditCard")) {

                                    System.out.println("Enter credit limit:");
                                    double limit = sc.nextDouble();

                                    if (limit >= finalAmount) {
                                        paymentSuccess = true;
                                    } else {
                                        System.out.println("Insufficient credit limit!");
                                    }

                                } else if (payment.equalsIgnoreCase("COD")) {

                                    if (finalAmount < 10000) {
                                        paymentSuccess = true;
                                    } else {
                                        System.out.println("COD not available for this order!");
                                    }

                                } else {
                                    System.out.println("Invalid payment method!");
                                }

                                if (paymentSuccess) {

                                    System.out.println("\n========== ORDER CONFIRMED ==========");
                                    System.out.println("Customer Name : " + name);
                                    System.out.println("Product       : " + product);
                                    System.out.println("Product Price : " + price);
                                    System.out.println("Discount      : " + discount);
                                    System.out.println("Delivery      : " + deliveryCharge);
                                    System.out.println("Final Amount  : " + finalAmount);
                                    System.out.println("Payment       : " + payment);
                                    System.out.println("Your order has been placed successfully!");

                                } else {
                                    System.out.println("Payment failed!");
                                }

                            }

                        } else {
                            System.out.println("Your budget is insufficient!");
                        }

                    } else {
                        System.out.println("Product is out of stock!");
                    }

                } else {
                    System.out.println("Selected product is unavailable!");
                }

            } else {
                System.out.println("Invalid username or password!");
            }

        } else {
            System.out.println("Please register before shopping!");
        }

        sc.close();
    }
}
