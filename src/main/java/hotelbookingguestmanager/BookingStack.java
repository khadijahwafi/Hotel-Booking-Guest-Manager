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
        System.out.println("Record Pushed: Booking ID " + newBooking.bookingID + " (Guest: " + newBooking.guest.name + ")");
        System.out.println("Record Pushed: Booking ID " + newBooking.bookingID +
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
        System.out.println("Record Popped: Booking ID " + poppedNode.bookingID + " has been removed from history.");
        System.out.println("Record Popped: Booking ID " + poppedNode.bookingID +
                           " has been removed from history.");
        return poppedNode;
    }

    // PEEK: view the most recent record without removing it
    public BookingNode peek() {
        if (top == null) {
            return null;
        }
        return top;
    }

    // DISPLAY: show all history (LIFO)
    public void displayStack() {
        if (top == null) {
            System.out.println("No check-out or cancellation history available.");
            return;
        }
        System.out.println("\n--- CHECK-OUT / CANCELLATION HISTORY (LATEST TO OLDEST) ---");
        System.out.printf("%-12s %-15s %-10s %-12s %-10s\n","Booking ID", "Guest Name", "Room", "Total(RM)", "Status");
        System.out.printf("%-12s %-15s %-10s %-12s %-10s\n",
                "Booking ID", "Guest Name", "Room", "Total(RM)", "Status");
        System.out.println("------------------------------------------------------------------");
        BookingNode current = top;
        while (current != null) {
            String roomNo = (current.room != null) ? current.room.roomNo : "-";
            String status = (current.room != null) ? current.room.status : "Cancelled";
            System.out.printf("%-12s %-15s %-10s %-12.2f %-10s\n",
                    current.bookingID,
                    current.guest.name,
                    roomNo,
                    current.total,
                    status);
            current = current.next;
        }
    }
}