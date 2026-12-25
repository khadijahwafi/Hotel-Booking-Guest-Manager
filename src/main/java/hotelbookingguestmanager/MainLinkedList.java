/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class MainLinkedList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GuestLinkedList list = new GuestLinkedList();

        int choice;
        do {
            System.out.println("\n==============================================");
            System.out.println("   GUEST LINKED LIST MENU   ");
            System.out.println("==============================================");
            System.out.println("1. Display All Rooms (Check Availability)");
            System.out.println("2. Add New Guest + Booking (Auto Price)");
            System.out.println("3. Remove Guest (Free Room)");
            System.out.println("4. Update Guest / Room / Dates");
            System.out.println("5. Display All Guests & Bookings");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
        
            while (!input.hasNextInt()) {
                System.out.print("Please enter a number only: ");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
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
                    System.out.print("Enter Room Number (101/102/201/202/301): ");
                    String roomNo = input.nextLine();

                    list.addGuest(guestID, name, phone, ic,
                            bookingID, checkIn, checkOut, roomNo);
                    break;

                case 3:
                    System.out.print("Enter Guest ID to remove: ");
                    String removeID = input.nextLine();
                    list.removeGuest(removeID);
                    break;

                case 4:
                    System.out.println("\n--- UPDATE GUEST / ROOM / DATES ---");
                    System.out.print("Enter Guest ID to update: ");
                    String updateID = input.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = input.nextLine();
                    System.out.print("Enter New Phone: ");
                    String newPhone = input.nextLine();
                    System.out.print("Enter New Room Number (101/102/201/202/301): ");
                    String newRoomNo = input.nextLine();
                    System.out.print("Enter New Check-In Date (YYYY-MM-DD): ");
                    String newCheckIn = input.nextLine();
                    System.out.print("Enter New Check-Out Date (YYYY-MM-DD): ");
                    String newCheckOut = input.nextLine();
                    list.updateGuest(updateID, newName, newPhone,
                            newRoomNo, newCheckIn, newCheckOut);
                    break;

                case 5:
                    list.displayGuests();
                    break;

                case 0:
                    System.out.println("Exiting Linked List Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        input.close();
    }
}