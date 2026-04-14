package com.pulralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        // we must set our variables
        int numTickets;
        String firstName;
        String lastName;
        String date;
        DateTimeFormatter formatter;

        Scanner input = new Scanner(System.in);

        // Now we must ask the user for their full name
        System.out.print("Enter your first name: ");
        firstName = input.nextLine().strip();

        System.out.print("Enter your Last name: ");
        lastName = input.nextLine().strip();

        // Now we must confirm the date the user sets
        System.out.print("What date will you be coming (MM/dd/yyyy):  ");
        date = input.nextLine();

        formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        LocalDate showDate = LocalDate.parse(date, formatter);

        // Now we must confirm have many tickets are purchased
        System.out.println("How many tickets would you like? ");
        numTickets = input.nextInt();

        String ticketWord;

        if (numTickets == 1) {
            ticketWord = "ticket";
        }
        else {
            ticketWord = "tickets";
        }

        // now we can display the results
        System.out.println(numTickets + " " + ticketWord + " reserved for " + showDate + " under " + lastName + ", " + firstName);

    }


}
