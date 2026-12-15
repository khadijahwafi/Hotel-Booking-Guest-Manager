/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author User
 */
public class BookingStack {
    
    // Menggunakan BookingNode sebagai asas untuk Stack
    private BookingNode top;

    public BookingStack() {
        this.top = null;
    }

    // ============================
    // PUSH - Tambah rekod ke dalam Stack (Simpan sejarah)
    // ============================
    public void push(BookingNode newBooking) {
        if (top == null) {
            top = newBooking;
        } else {
            newBooking.next = top; // Node baru menunjuk ke top sedia ada
            top = newBooking;      // Node baru menjadi top baru
        }
        System.out.println("Record Pushed: Booking ID " + newBooking.bookingID + 
                           " (Guest: " + newBooking.guest.name + ")");
    }

    // ============================
    // POP - Keluarkan rekod terakhir (Undo pembatalan / view latest check-out)
    // ============================
    public BookingNode pop() {
        if (top == null) {
            System.out.println("Stack is empty. No check-out history to undo.");
            return null;
        }
        
        BookingNode poppedNode = top;
        top = top.next; // Alihkan top ke node seterusnya
        poppedNode.next = null; // Putuskan sambungan
        
        System.out.println("Record Popped: Booking ID " + poppedNode.bookingID + 
                           " has been removed from history.");
        return poppedNode;
    }

    // ============================
    // PEEK - Lihat rekod terakhir tanpa membuangnya
    // ============================
    public BookingNode peek() {
        if (top == null) {
            return null;
        }
        return top;
    }

    // ============================
    // DISPLAY - Display All History (LIFO - Last In First Out)
    // ============================
    public void displayStack() {
        if (top == null) {
            System.out.println("No check-out or cancellation history available.");
            return;
        }
        
        System.out.println("\n--- CHECK-OUT / CANCELLATION HISTORY (LATEST TO OLDEST) ---");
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