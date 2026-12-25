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

public class MainStack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Shared Linked List
        GuestLinkedList guestList = new GuestLinkedList();
        BookingStack historyStack = new BookingStack();

        // Sample guests already checked-in
        guestList.addGuest("G001", "Ali bin Abu", "0123456789", "900101-01-1234",
                "B001", "2026-12-01", "2026-12-04", "101");
        guestList.addGuest("G002", "Siti Nurhaliza", "0198765432", "880202-02-5678",
                "B002", "2026-12-02", "2026-12-05", "201");

        int choice;
        do {
            System.out.println("\n==============================================");
            System.out.println("   CHECK-OUT STACK MENU (SYAIRUL & LUTFI)");
            System.out.println("==============================================");
            System.out.println("1. Record Check-Out (Push from Linked List)");
            System.out.println("2. View Latest Check-Out (Peek)");
            System.out.println("3. Undo Last Check-Out (Pop)");
            System.out.println("4. Display Check-Out History");
            System.out.println("5. Show Current Guests in Linked List");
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
                    System.out.println("\n--- RECORD CHECK-OUT ---");
                    guestList.displayGuests();

                    System.out.print("Enter Guest ID to check-out: ");
                    String guestID = input.nextLine();

                    // 1. Find guest in Linked List (using existing method)
                    GuestNode guest = guestList.findGuest(guestID);
                    if (guest == null) {
                        System.out.println("Guest ID " + guestID + " not found.");
                        break;
                    }
                    if (guest.booking == null) {
                        System.out.println("Guest has no booking record.");
                        break;
                    }

                    // 2. Get BookingNode (already has guest + room references)
                    BookingNode checkedOut = guest.booking;

                    // 3. Mark room as Available
                    if (checkedOut.room != null) {
                        checkedOut.room.status = "Available";
                    }

                    // 4. Push into Stack
                    historyStack.push(checkedOut);

                    // 5. Remove guest from Linked List (using existing method)
                    guestList.removeGuest(guestID);

                    System.out.println("Room " +
                            (checkedOut.room != null ? checkedOut.room.roomNo : "-") +
                            " is now Available.");
                    break;

                case 2:
                    BookingNode latest = historyStack.peek();
                    if (latest == null) {
                        System.out.println("No check-out history.");
                    } else {
                        System.out.println("Latest Check-Out -> Booking ID: " + latest.bookingID);
                        System.out.println("Guest Name: " + latest.guest.name);
                        System.out.println("Room: " + (latest.room != null ? latest.room.roomNo : "-"));
                        System.out.println("Total: RM" + latest.total);
                    }
                    break;

                case 3:
                    System.out.println("\n--- UNDO LAST CHECK-OUT (POP) ---");
                    BookingNode popped = historyStack.pop();
                    if (popped != null) {
                        // Put room back to Booked
                        if (popped.room != null) {
                            popped.room.status = "Booked";
                        }
                        // Add guest back to linked list
                        guestList.addGuest(
                                popped.guest.guestID,
                                popped.guest.name,
                                popped.guest.phone,
                                popped.guest.icPassport,
                                popped.bookingID,
                                popped.checkInDate,
                                popped.checkOutDate,
                                popped.room.roomNo
                        );
                        System.out.println("Undo successful: Guest " +
                                popped.guest.name + " restored to list.");
                    }
                    break;

                case 4:
                    historyStack.displayStack();
                    break;

                case 5:
                    guestList.displayGuests();
                    guestList.displayRooms();
                    break;

                case 0:
                    System.out.println("Exiting Stack Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        input.close();
    }
}