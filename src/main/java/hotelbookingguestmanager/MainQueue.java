/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author ADmin
 */


import java.util.Scanner;

public class MainQueue {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create Guest Linked List and Booking Queue
        GuestLinkedList list = new GuestLinkedList();
        BookingQueue queue = new BookingQueue(list);

        int choice;

        do {
            System.out.println("\n==============================================");
            System.out.println("       HOTEL BOOKING WAITING QUEUE");
            System.out.println("==============================================");
            System.out.println("1. Add Guest to Waiting Queue (Enqueue)");
            System.out.println("2. Process Waiting Booking (Dequeue)");
            System.out.println("3. View Next Waiting Guest (Peek)");
            System.out.println("4. Display All Waiting Guests");
            System.out.println("5. Cancel Waiting Booking");
            System.out.println("6. Display Queue Size");
            System.out.println("7. Display Room Availability");
            System.out.println("0. Exit");
            System.out.println("==============================================");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Please enter a number only: ");
                input.next();
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                // ENQUEUE
                case 1:

                    System.out.println("\n--- ADD WAITING BOOKING ---");
                    System.out.print("Enter Guest ID: ");
                    String guestID = input.nextLine();
                    System.out.print("Enter Guest Name: ");
                    String name = input.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phone = input.nextLine();
                    System.out.print("Enter IC/Passport: ");
                    String ic = input.nextLine();
                    System.out.print("Enter Booking ID: ");
                    String bookingID = input.nextLine();
                    System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
                    String checkIn = input.nextLine();
                    System.out.print("Enter Check-Out Date (YYYY-MM-DD): ");
                    String checkOut = input.nextLine();
                    System.out.print("Enter Requested Room Number: ");
                    String roomNo = input.nextLine();
                    
                    queue.enqueue(guestID, name, phone, ic, bookingID, checkIn, checkOut, roomNo);

                    break;

                // DEQUEUE
                case 2:

                    queue.dequeue();

                    break;

                // PEEK
                case 3:

                    queue.peek();

                    break;

                // DISPLAY QUEUE
                case 4:

                    queue.displayQueue();

                    break;

                // CANCEL BOOKING
                case 5:

                    System.out.print("Enter Guest ID to cancel: ");
                    String cancelID = input.nextLine();
                    queue.cancelBooking(cancelID);

                    break;

                // GET QUEUE SIZE
                case 6:

                    System.out.println("Total Waiting Guests: " + queue.getSize());

                    break;

                // DISPLAY ROOM AVAILABILITY
                case 7:

                    list.displayRooms();

                    break;

                case 0:

                    System.out.println("\nThank you for using Hotel Booking Waiting Queue.");

                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");

            }

        } while (choice != 0);

        input.close();
    }
}
