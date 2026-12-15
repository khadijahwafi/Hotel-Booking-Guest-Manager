/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author User
 */
public class GuestLinkedList {
    private GuestNode head;

    public GuestLinkedList() {
        this.head = null;
    }

    // ============================
    // ADD - insert a new guest at the end of the list
    // ============================
    public void addGuest(String guestID, String name, String phone, String icPassport) {
        GuestNode newGuest = new GuestNode(guestID, name, phone, icPassport);

        if (head == null) {
            head = newGuest;
        } else {
            GuestNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newGuest;
        }
        System.out.println("Guest " + name + " has been added successfully.");
    }

    // ============================
    // REMOVE - delete a guest by Guest ID
    // ============================
    public boolean removeGuest(String guestID) {
        if (head == null) {
            System.out.println("The guest list is empty. Nothing to remove.");
            return false;
        }

        if (head.guestID.equals(guestID)) {
            head = head.next;
            System.out.println("Guest ID " + guestID + " has been removed.");
            return true;
        }

        GuestNode current = head;
        while (current.next != null && !current.next.guestID.equals(guestID)) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Guest ID " + guestID + " was not found.");
            return false;
        } else {
            current.next = current.next.next;
            System.out.println("Guest ID " + guestID + " has been removed.");
            return true;
        }
    }

    // ============================
    // UPDATE - update guest phone and name
    // ============================
    public boolean updateGuest(String guestID, String newPhone, String newName) {
        GuestNode current = head;
        while (current != null) {
            if (current.guestID.equals(guestID)) {
                current.phone = newPhone;
                current.name = newName;
                System.out.println("Guest ID " + guestID + " has been updated.");
                return true;
            }
            current = current.next;
        }
        System.out.println("Guest ID " + guestID + " was not found for update.");
        return false;
    }

    // ============================
    // DISPLAY - show all guest records
    // ============================
    public void displayGuests() {
        if (head == null) {
            System.out.println("No guest records available.");
            return;
        }
        System.out.println("\n--- GUEST RECORDS ---");
        System.out.printf("%-10s %-22s %-16s %-16s\n", "Guest ID", "Name", "Phone", "IC/Passport");
        System.out.println("--------------------------------------------------------------------");
        GuestNode current = head;
        while (current != null) {
            System.out.printf("%-10s %-22s %-16s %-16s\n",
                    current.guestID, current.name, current.phone, current.icPassport);
            current = current.next;
        }
    }

    // Helper: find a guest node by ID (used by other modules later)
    public GuestNode findGuest(String guestID) {
        GuestNode current = head;
        while (current != null) {
            if (current.guestID.equals(guestID)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }
}