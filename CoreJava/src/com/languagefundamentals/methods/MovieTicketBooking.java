package com.languagefundamentals.methods;

import java.util.Scanner;

public class MovieTicketBooking {

    void bookingConfirmation(String movieName, String theatreName,
                             int numberOfTickets) {

        System.out.println("\n----- Booking Confirmation -----");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Theatre Name: " + theatreName);
        System.out.println("Number of Tickets: " + numberOfTickets);
        System.out.println("Booking Confirmed Successfully!");

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Movie Name: ");
        String movie = sc.nextLine();

        System.out.print("Enter Theatre Name: ");
        String theatre = sc.nextLine();

        System.out.print("Enter Number of Tickets: ");
        int tickets = sc.nextInt();

        MovieTicketBooking booking = new MovieTicketBooking();

        booking.bookingConfirmation(movie, theatre, tickets);

        sc.close();
    }
}