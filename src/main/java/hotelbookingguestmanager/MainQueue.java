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

        // ============================================
        // CREATE SHARED OBJECTS
        // ============================================
        GuestLinkedList list = new GuestLinkedList();

        BookingQueue queue = new BookingQueue(list);

        int choice;

        do {
            System.out.println("\n==============================================");
            System.out.println("       HOTEL BOOKING MANAGEMENT SYSTEM");
            System.out.println("==============================================");
            System.out.println("1. Guest Linked List Management");
            System.out.println("2. Booking Waiting Queue Management");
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

                // ====================================
                // GUEST LINKED LIST MENU
                // ====================================
                case 1:

                    int linkedChoice;

                    do {
                        System.out.println("\n==============================================");
                        System.out.println("          GUEST LINKED LIST MENU");
                        System.out.println("==============================================");
                        System.out.println("1. Display All Rooms");
                        System.out.println("2. Add New Guest + Booking");
                        System.out.println("3. Remove Guest (Free Room)");
                        System.out.println("4. Update Guest / Room / Dates");
                        System.out.println("5. Display All Guests & Bookings");
                        System.out.println("0. Back to Main Menu");
                        System.out.println("==============================================");
                        System.out.print("Enter your choice: ");

                        while (!input.hasNextInt()) {
                            System.out.print("Please enter a number only: ");
                            input.next();
                        }

                        linkedChoice = input.nextInt();
                        input.nextLine();

                        switch (linkedChoice) {

                            case 1:

                                list.displayRooms();
                                break;

                            case 2:

                                System.out.println("\n--- ADD GUEST + BOOKING ---");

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

                                System.out.print("Enter Room Number: ");
                                String roomNo = input.nextLine();

                                list.addGuest(
                                    guestID,
                                    name,
                                    phone,
                                    ic,
                                    bookingID,
                                    checkIn,
                                    checkOut,
                                    roomNo
                                );

                                break;

                            case 3:

                                System.out.print("Enter Guest ID to remove: ");

                                String removeID = input.nextLine();

                                list.removeGuest(removeID);

                                break;

                            case 4:

                                System.out.println("\n--- UPDATE GUEST / ROOM / DATES ---");

                                System.out.print("Enter Guest ID: ");
                                String updateID = input.nextLine();

                                System.out.print("Enter New Name: ");
                                String newName = input.nextLine();

                                System.out.print("Enter New Phone: ");
                                String newPhone = input.nextLine();

                                System.out.print("Enter New Room Number: ");
                                String newRoomNo = input.nextLine();

                                System.out.print("Enter New Check-In Date: ");
                                String newCheckIn = input.nextLine();

                                System.out.print("Enter New Check-Out Date: ");
                                String newCheckOut = input.nextLine();

                                list.updateGuest(
                                    updateID,
                                    newName,
                                    newPhone,
                                    newRoomNo,
                                    newCheckIn,
                                    newCheckOut
                                );

                                break;

                            case 5:

                                list.displayGuests();

                                break;

                            case 0:

                                System.out.println("Returning to Main Menu...");

                                break;

                            default:

                                System.out.println("Invalid choice.");

                        }

                    } while (linkedChoice != 0);

                    break;

                // ====================================
                // BOOKING QUEUE MENU
                // ====================================
                case 2:

                    int queueChoice;

                    do {
                        System.out.println("\n==============================================");
                        System.out.println("          BOOKING WAITING QUEUE MENU");
                        System.out.println("==============================================");
                        System.out.println("1. Add Guest to Waiting Queue (Enqueue)");
                        System.out.println("2. Process Waiting Booking (Dequeue)");
                        System.out.println("3. View Next Waiting Guest (Peek)");
                        System.out.println("4. Display All Waiting Guests");
                        System.out.println("5. Cancel Waiting Booking");
                        System.out.println("6. Display Queue Size");
                        System.out.println("7. Display Room Availability");
                        System.out.println("0. Back to Main Menu");
                        System.out.println("==============================================");
                        System.out.print("Enter your choice: ");

                        while (!input.hasNextInt()) {
                            System.out.print("Please enter a number only: ");
                            input.next();
                        }

                        queueChoice = input.nextInt();
                        input.nextLine();

                        switch (queueChoice) {

                            case 1:
                                System.out.println("\n--- ADD WAITING BOOKING ---");

                                System.out.print("Enter Guest ID: ");
                                String qGuestID = input.nextLine();

                                System.out.print("Enter Guest Name: ");
                                String qName = input.nextLine();

                                System.out.print("Enter Phone Number: ");
                                String qPhone = input.nextLine();

                                System.out.print("Enter IC/Passport: ");
                                String qIC = input.nextLine();

                                System.out.print("Enter Booking ID: ");
                                String qBookingID = input.nextLine();

                                System.out.print("Enter Check-In Date: ");
                                String qCheckIn = input.nextLine();

                                System.out.print("Enter Check-Out Date: ");
                                String qCheckOut = input.nextLine();

                                System.out.print("Enter Requested Room Number: ");
                                String qRoomNo = input.nextLine();

                                queue.enqueue(
                                    qGuestID,
                                    qName,
                                    qPhone,
                                    qIC,
                                    qBookingID,
                                    qCheckIn,
                                    qCheckOut,
                                    qRoomNo
                                );

                                break;

                            case 2:
                                queue.dequeue();

                                break;

                            case 3:
                                queue.peek();

                                break;

                            case 4:
                                queue.displayQueue();

                                break;

                            case 5:
                                System.out.print("Enter Guest ID to cancel: ");

                                String cancelID = input.nextLine();

                                queue.cancelBooking(cancelID);

                                break;

                            case 6:
                                System.out.println(
                                    "Total Waiting Guests: " + queue.getSize()
                                );

                                break;

                            case 7:
                                list.displayRooms();

                                break;

                            case 0:
                                System.out.println("Returning to Main Menu...");

                                break;

                            default:
                                System.out.println("Invalid choice.");

                        }

                    } while (queueChoice != 0);

                    break;

                case 0:
                    System.out.println("\nThank you for using Hotel Booking System.");

                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");

            }

        } while (choice != 0);

        input.close();
    }
}
