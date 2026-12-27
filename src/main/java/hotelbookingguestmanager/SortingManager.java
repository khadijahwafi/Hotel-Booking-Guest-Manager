/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author ADmin
 */
import java.time.LocalDate;

public class SortingManager {

    // ============================================
    // SORT BY CHECK-IN DATE
    // ============================================
    public void bubbleSortByCheckInDate(BookingNode[] bookings, boolean ascending) {
        int n = bookings.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                LocalDate date1 = LocalDate.parse(bookings[j].checkInDate);
                LocalDate date2 = LocalDate.parse(bookings[j + 1].checkInDate);
                if ((ascending && date1.isAfter(date2)) ||
                    (!ascending && date1.isBefore(date2))) {
                    BookingNode temp = bookings[j];
                    bookings[j] = bookings[j + 1];   // FIXED (sebelum ni salah)
                    bookings[j + 1] = temp;
                }
            }
        }
    }

    // ============================================
    // SORT BY NUMBER OF NIGHTS
    // ============================================
    public void bubbleSortByNights(BookingNode[] bookings, boolean ascending) {
        int n = bookings.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if ((ascending && bookings[j].nights > bookings[j + 1].nights) ||
                    (!ascending && bookings[j].nights < bookings[j + 1].nights)) {
                    BookingNode temp = bookings[j];
                    bookings[j] = bookings[j + 1];
                    bookings[j + 1] = temp;
                }
            }
        }
    }

    // ============================================
    // SORT BY GUEST NAME (via BookingNode.guest.name)
    // ============================================
    public void bubbleSortByGuestName(BookingNode[] bookings, boolean ascending) {
        int n = bookings.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int cmp = bookings[j].guest.name
                        .compareToIgnoreCase(bookings[j + 1].guest.name);
                if ((ascending && cmp > 0) || (!ascending && cmp < 0)) {
                    BookingNode temp = bookings[j];
                    bookings[j] = bookings[j + 1];
                    bookings[j + 1] = temp;
                }
            }
        }
    }

    // ============================================
    // SORT BY TOTAL PRICE
    // ============================================
    public void bubbleSortByPrice(BookingNode[] bookings, boolean ascending) {
        int n = bookings.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if ((ascending && bookings[j].total > bookings[j + 1].total) ||
                    (!ascending && bookings[j].total < bookings[j + 1].total)) {
                    BookingNode temp = bookings[j];
                    bookings[j] = bookings[j + 1];
                    bookings[j + 1] = temp;
                }
            }
        }
    }
}