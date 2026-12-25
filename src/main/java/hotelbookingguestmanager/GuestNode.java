/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author ADmin
 */
public class GuestNode {
    public String guestID;
    public String name;
    public String phone;
    public String icPassport;

    public BookingNode booking; // relationship to booking
    public GuestNode next;

    // Constructor 4-parameter (untuk Queue/Stack)
    public GuestNode(String guestID, String name, String phone, String icPassport) {
        this.guestID = guestID;
        this.name = name;
        this.phone = phone;
        this.icPassport = icPassport;
        this.booking = null;
        this.next = null;
    }

    // Constructor 5-parameter (untuk Linked List)
    public GuestNode(String guestID, String name, String phone, String icPassport,
                     BookingNode booking) {
        this.guestID = guestID;
        this.name = name;
        this.phone = phone;
        this.icPassport = icPassport;
        this.booking = booking;
        this.next = null;
    }

    public void displayGuest() {
        System.out.println("Guest ID: " + guestID);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("IC/Passport: " + icPassport);
    }
}
