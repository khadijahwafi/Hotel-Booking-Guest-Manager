/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;
import java.util.Scanner;
/**
 *
 * @author User
 */
import java.util.Scanner;

public class Searching {

    // ============================================
    // FIND GUEST (by ID or Name) — Linear Sequential Search
    // ============================================
    public static GuestNode findGuest(GuestNode head, String searchValue, int choice) {
        GuestNode current = head;
        GuestNode firstMatch = null;

        while (current != null) {
            if (choice == 1 && current.guestID.equalsIgnoreCase(searchValue)) {
                current.displayGuest();
                return current;
            } else if (choice == 2 && current.name.equalsIgnoreCase(searchValue)) {
                current.displayGuest();
                if (firstMatch == null) {
                    firstMatch = current;
                }
            }
            current = current.next;
        }

        if (firstMatch == null) {
            System.out.println("Guest not found.");
        }
        return firstMatch;
    }

    // ============================================
    // SEARCH GUEST BY ID
    // ============================================
    public static void SearchGuestID(GuestLinkedList guestList, Scanner input) {
        System.out.print("Enter Guest ID: ");
        String guestID = input.nextLine();

        GuestNode result = findGuest(guestList.getHead(), guestID, 1);

        if (result != null) {
            System.out.println("Guest found!");
        } else {
            System.out.println("Could not find the guest.");
        }
    }

    // ============================================
    // SEARCH GUEST BY NAME
    // ============================================
    public static void SearchGuestName(GuestLinkedList guestList, Scanner input) {
        System.out.print("Enter Guest Name: ");
        String name = input.nextLine();

        GuestNode result = findGuest(guestList.getHead(), name, 2);

        if (result != null) {
            System.out.println("Guest found!");
        } else {
            System.out.println("Could not find the guest.");
        }
    }

    // ============================================
    // FIND BOOKING (by Booking ID or Room No) — Linear Sequential Search
    // ============================================
    public static BookingNode findBooking(BookingNode[] bookings, String searchValue, int choice) {
        for (int i = 0; i < bookings.length; i++) {
            if (choice == 1 && bookings[i].bookingID.equalsIgnoreCase(searchValue)) {
                bookings[i].displayBooking();
                return bookings[i];
            } else if (choice == 2 && bookings[i].room != null &&
                       bookings[i].room.roomNo.equalsIgnoreCase(searchValue)) {
                bookings[i].displayBooking();
                return bookings[i];
            }
        }
        return null;
    }

    // ============================================
    // SEARCH BOOKING BY BOOKING ID
    // ============================================
    public static void SearchBooking(GuestLinkedList guestList, Scanner input) {
        System.out.print("Enter the booking ID: ");
        String bookingID = input.nextLine();

        BookingNode[] bookings = guestList.getAllBookings();
        BookingNode result = findBooking(bookings, bookingID, 1);

        if (result != null) {
            System.out.println("Booking found!");
        } else {
            System.out.println("No booking found.");
        }
    }

    // ============================================
    // SEARCH ROOM BY ROOM NUMBER
    // ============================================
    public static void SearchRoom(GuestLinkedList guestList, Scanner input) {
        System.out.print("Enter the room number: ");
        String roomNum = input.nextLine();

        BookingNode[] bookings = guestList.getAllBookings();
        BookingNode result = findBooking(bookings, roomNum, 2);

        if (result != null) {
            System.out.println("Room number found!");
        } else {
            System.out.println("No room number found.");
        }
    }
}