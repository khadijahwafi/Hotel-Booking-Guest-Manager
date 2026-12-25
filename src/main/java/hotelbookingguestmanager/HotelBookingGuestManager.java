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

public class HotelBookingGuestManager {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Shared Linked List (used by all structures)
        GuestLinkedList guestList = new GuestLinkedList();
        BookingQueue queue = new BookingQueue(guestList);
        BookingStack historyStack = new BookingStack();

        int choice;
        do {
            System.out.println("\n==============================================");
            System.out.println("      HOTEL BOOKING AND GUEST MANAGER");
            System.out.println("==============================================");
            System.out.println("--- LINKED LIST (SYAIRUL) ---");
            System.out.println("1. Display All Rooms (Check Availability)");
            System.out.println("2. Add New Guest + Booking (Auto Price)");
            System.out.println("3. Remove Guest (Free Room)");
            System.out.println("4. Update Guest / Room / Dates");
            System.out.println("5. Display All Guests & Bookings");
            System.out.println("\n--- WAITING QUEUE (LUTFI) ---");
            System.out.println("6. Add Guest to Waiting Queue (Enqueue)");
            System.out.println("7. Process Waiting Booking (Dequeue)");
            System.out.println("8. View Next Waiting Guest (Peek)");
            System.out.println("9. Display All Waiting Guests");
            System.out.println("10. Cancel Waiting Booking");
            System.out.println("11. Display Queue Size");
            System.out.println("\n--- CHECK-OUT STACK (SYAIRUL & LUTFI) ---");
            System.out.println("12. Record Check-Out (Push)");
            System.out.println("13. View Latest Check-Out (Peek)");
            System.out.println("14. Undo Last Check-Out (Pop)");
            System.out.println("15. Display Check-Out History");
            System.out.println("\n0. Exit");
            System.out.println("==============================================");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Please enter a number only: ");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                // ============================================
                // LINKED LIST OPERATIONS (SYAIRUL)
                // ============================================
                case 1:
                    guestList.displayRooms();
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

                    guestList.addGuest(guestID, name, phone, ic,
                            bookingID, checkIn, checkOut, roomNo);
                    break;

                case 3:
                    System.out.print("Enter Guest ID to remove: ");
                    String removeID = input.nextLine();
                    guestList.removeGuest(removeID);
                    break;

                case 4:
                    System.out.println("\n--- UPDATE GUEST / ROOM / DATES ---");
                    System.out.print("Enter Guest ID to update: ");
                    String updateID = input.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = input.nextLine();
                    System.out.print("Enter New Phone: ");
                    String newPhone = input.nextLine();
                    System.out.print("Enter New Room Number: ");
                    String newRoomNo = input.nextLine();
                    System.out.print("Enter New Check-In Date (YYYY-MM-DD): ");
                    String newCheckIn = input.nextLine();
                    System.out.print("Enter New Check-Out Date (YYYY-MM-DD): ");
                    String newCheckOut = input.nextLine();
                    guestList.updateGuest(updateID, newName, newPhone,
                            newRoomNo, newCheckIn, newCheckOut);
                    break;

                case 5:
                    guestList.displayGuests();
                    break;

                // ============================================
                // QUEUE OPERATIONS (LUTFI)
                // ============================================
                case 6:
                    System.out.println("\n--- ADD WAITING BOOKING ---");
                    System.out.print("Enter Guest ID: ");
                    String qGuestID = input.nextLine();
                    System.out.print("Enter Guest Name: ");
                    String qName = input.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String qPhone = input.nextLine();
                    System.out.print("Enter IC/Passport: ");
                    String qIc = input.nextLine();
                    System.out.print("Enter Booking ID: ");
                    String qBookingID = input.nextLine();
                    System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
                    String qCheckIn = input.nextLine();
                    System.out.print("Enter Check-Out Date (YYYY-MM-DD): ");
                    String qCheckOut = input.nextLine();
                    System.out.print("Enter Requested Room Number: ");
                    String qRoomNo = input.nextLine();

                    queue.enqueue(qGuestID, qName, qPhone, qIc,
                            qBookingID, qCheckIn, qCheckOut, qRoomNo);
                    break;

                case 7:
                    queue.dequeue();
                    break;

                case 8:
                    queue.peek();
                    break;

                case 9:
                    queue.displayQueue();
                    break;

                case 10:
                    System.out.print("Enter Guest ID to cancel: ");
                    String cancelID = input.nextLine();
                    queue.cancelBooking(cancelID);
                    break;

                case 11:
                    System.out.println("Total Waiting Guests: " + queue.getSize());
                    break;

                // ============================================
                // STACK OPERATIONS (SYAIRUL & LUTFI)
                // ============================================
                case 12:
                    System.out.println("\n--- RECORD CHECK-OUT (PUSH) ---");
                    guestList.displayGuests();

                    System.out.print("Enter Guest ID to check-out: ");
                    String coGuestID = input.nextLine();

                    GuestNode guest = guestList.findGuest(coGuestID);
                    if (guest == null) {
                        System.out.println("Guest ID " + coGuestID + " not found.");
                        break;
                    }
                    if (guest.booking == null) {
                        System.out.println("Guest has no booking record.");
                        break;
                    }

                    BookingNode checkedOut = guest.booking;
                    if (checkedOut.room != null) {
                        checkedOut.room.status = "Available";
                    }
                    historyStack.push(checkedOut);
                    guestList.removeGuest(coGuestID);

                    System.out.println("Room " +
                            (checkedOut.room != null ? checkedOut.room.roomNo : "-") +
                            " is now Available.");
                    break;

                case 13:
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

                case 14:
                    System.out.println("\n--- UNDO LAST CHECK-OUT (POP) ---");
                    BookingNode popped = historyStack.pop();
                    if (popped != null) {
                        if (popped.room != null) {
                            popped.room.status = "Booked";
                        }
                        guestList.addGuestRecord(popped.guest);
                        System.out.println("Undo successful: Guest " +
                                popped.guest.name + " restored to list.");
                    }
                    break;

                case 15:
                    historyStack.displayStack();
                    break;

                // ============================================
                // EXIT
                // ============================================
                case 0:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
}