/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;
import java.time.LocalDate;

/**
 *
 * @author ASUS
 */
public class SortingManager {
// ==========================================
    // GET BOOKING RECORDS FROM GUEST LINKED LIST
    // ==========================================
    public BookingNode[] getBookingsFromGuestList(GuestLinkedList guestList) {

        int count = 0;

        // Start from the first guest in the linked list
        GuestNode current = guestList.getHead();

        // Count how many guests have booking records
        while (current != null) {
            if (current.booking != null) {
                count++;
            }

            // Move to the next guest node
            current = current.next;
        }

        // Create a temporary array to store booking references
        BookingNode[] bookings = new BookingNode[count];

        current = guestList.getHead();
        int index = 0;

        // Copy each available booking reference into the array
        while (current != null) {
            if (current.booking != null) {
                bookings[index] = current.booking;
                index++;
            }

            current = current.next;
        }

        // Return the array containing all booking records
        return bookings;
    }

    // ==========================================
    // BUBBLE SORT BY TOTAL BOOKING PRICE
    // ==========================================
    public void bubbleSortByPrice(BookingNode[] bookings, boolean ascending) {

        int n = bookings.length;

        // Repeat the sorting process until all records are sorted
        for (int i = 0; i < n - 1; i++) {

            // Compare adjacent booking records
            for (int j = 0; j < n - i - 1; j++) {

                // Check whether the records need to be swapped
                if ((ascending && bookings[j].total > bookings[j + 1].total)
                        || (!ascending && bookings[j].total < bookings[j + 1].total)) {

                    // Swap the two booking records
                    BookingNode temp = bookings[j];
                    bookings[j] = bookings[j + 1];
                    bookings[j + 1] = temp;
                }
            }
        }
    }

    // ==========================================
    // BUBBLE SORT BY GUEST NAME
    // ==========================================
    public void bubbleSortByGuestName(BookingNode[] bookings, boolean ascending) {

        int n = bookings.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                // Get the names from the related GuestNode objects
                String name1 = bookings[j].guest.name;
                String name2 = bookings[j + 1].guest.name;

                // Compare guest names alphabetically
                if ((ascending && name1.compareToIgnoreCase(name2) > 0)
                        || (!ascending && name1.compareToIgnoreCase(name2) < 0)) {

                    // Swap the booking records
                    BookingNode temp = bookings[j];
                    bookings[j] = bookings[j + 1];
                    bookings[j + 1] = temp;
                }
            }
        }
    }
