/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author ADmin
 */
public class BookingNode {
    public String bookingID;
    public String checkInDate;
    public String checkOutDate;
    public int nights;
    public double total;

    public GuestNode guest;
    public RoomNode room;
    public BookingNode next;

    public BookingNode(String bookingID, String checkInDate, String checkOutDate,
                       int nights, double total, GuestNode guest, RoomNode room) {
        this.bookingID = bookingID;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.nights = nights;
        this.total = total;
        this.guest = guest;
        this.room = room;
        this.next = null;
    }

    public void displayBooking() {
        System.out.println("\nBooking ID: " + bookingID);
        if (guest != null) System.out.println("Guest Name: " + guest.name);
        if (room != null) System.out.println("Room Number: " + room.roomNo);
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Check-out Date: " + checkOutDate);
        System.out.println("Nights: " + nights);
        System.out.printf("Total Price: RM%.2f\n", total);
    }
}