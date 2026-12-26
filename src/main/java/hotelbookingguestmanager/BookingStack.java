/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author ADmin
 */
public class BookingStack {
    private BookingNode top;

    public BookingStack() {
        this.top = null;
    }

    // PUSH: add a booking record to the top of the stack
    public void push(BookingNode newBooking) {
        if (top == null) {
            top = newBooking;
        } else {
            newBooking.next = top;
            top = newBooking;
        }
        System.out.println("Check-out recorded: Booking ID " + newBooking.bookingID +
                           " (Guest: " + newBooking.guest.name + ")");
    }

    // POP: remove and return the most recent record
    public BookingNode pop() {
        if (top == null) {
            System.out.println("Stack is empty. No record to undo.");
            return null;
        }
        BookingNode poppedNode = top;
        top = top.next;
        poppedNode.next = null;
        System.out.println("Record Popped: Booking ID " + poppedNode.bookingID +
                           " removed from history.");
        return poppedNode;
    }

    // PEEK: view the most recent record without removing it
    public BookingNode peek() {
        if (top == null) return null;
        return top;
    }

    // DISPLAY: show all history (LIFO)
    public void displayStack() {
        if (top == null) {
            System.out.println("No check-out history available.");
            return;
        }
        System.out.println("\n--- CHECK-OUT HISTORY (LATEST TO OLDEST) ---");
        System.out.printf("%-12s %-18s %-10s %-12s\n",
                "Booking ID", "Guest Name", "Room", "Total(RM)");
        System.out.println("----------------------------------------------------------------");
        BookingNode current = top;
        while (current != null) {
            String roomNo = (current.room != null) ? current.room.roomNo : "-";
            System.out.printf("%-12s %-18s %-10s %-12.2f\n",
                    current.bookingID,
                    current.guest.name,
                    roomNo,
                    current.total);
            current = current.next;
        }
    }
}