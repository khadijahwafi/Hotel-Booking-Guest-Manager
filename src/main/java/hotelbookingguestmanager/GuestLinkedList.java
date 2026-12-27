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
import java.time.temporal.ChronoUnit;

public class GuestLinkedList {
    private GuestNode head;
    private RoomNode roomHead;

    public GuestLinkedList() {
        this.head = null;
        this.roomHead = null;
        initRooms();
    }

    // ============================================
    // PRE-DEFINE 5 ROOMS
    // ============================================
    private void initRooms() {
        addRoom("101", "Standard", 150.00, "Available");
        addRoom("102", "Standard", 150.00, "Available");
        addRoom("201", "Deluxe",   250.00, "Available");
        addRoom("202", "Deluxe",   250.00, "Available");
        addRoom("301", "Suite",    400.00, "Available");
    }

    private void addRoom(String roomNo, String type, double price, String status) {
        RoomNode newRoom = new RoomNode(roomNo, type, price, status);
        if (roomHead == null) {
            roomHead = newRoom;
        } else {
            RoomNode current = roomHead;
            while (current.next != null) current = current.next;
            current.next = newRoom;
        }
    }

    // ============================================
    // FIND ROOM / GUEST
    // ============================================
    public RoomNode findRoom(String roomNo) {
        RoomNode current = roomHead;
        while (current != null) {
            if (current.roomNo.equals(roomNo)) return current;
            current = current.next;
        }
        return null;
    }

    public GuestNode findGuest(String guestID) {
        GuestNode current = head;
        while (current != null) {
            if (current.guestID.equals(guestID)) return current;
            current = current.next;
        }
        return null;
    }

    // ============================================
    // GETTERS FOR SEARCHING / SORTING
    // ============================================
    public GuestNode getHead() {
        return head;
    }

    public BookingNode[] getAllBookings() {
        int count = 0;
        GuestNode current = head;
        while (current != null) {
            if (current.booking != null) count++;
            current = current.next;
        }

        BookingNode[] arr = new BookingNode[count];
        current = head;
        int i = 0;
        while (current != null) {
            if (current.booking != null) {
                arr[i++] = current.booking;
            }
            current = current.next;
        }
        return arr;
    }

    // ============================================
    // ADD GUEST RECORD (for Queue dequeue / Stack undo)
    // ============================================
    public void addGuestRecord(GuestNode guest) {
        if (head == null) {
            head = guest;
        } else {
            GuestNode current = head;
            while (current.next != null) current = current.next;
            current.next = guest;
        }
    }

    // ============================================
    // DISPLAY ROOMS
    // ============================================
    public void displayRooms() {
        System.out.println("\n--- HOTEL ROOMS (5 FIXED ROOMS) ---");
        System.out.printf("%-8s %-12s %-10s %-12s\n", "RoomNo", "Type", "Price", "Status");
        System.out.println("-------------------------------------------");
        RoomNode current = roomHead;
        while (current != null) {
            current.displayRoom();
            current = current.next;
        }
    }

    // ============================================
    // ADD GUEST + BOOKING (auto-calc nights & total)
    // ============================================
    public void addGuest(String guestID, String name, String phone, String ic,
                         String bookingID, String checkIn, String checkOut,
                         String roomNo) {

        RoomNode room = findRoom(roomNo);
        if (room == null) {
            System.out.println("Room " + roomNo + " does not exist.");
            return;
        }
        if (!room.status.equalsIgnoreCase("Available")) {
            System.out.println("Room " + roomNo + " is already booked.");
            return;
        }

        int nights;
        try {
            LocalDate in = LocalDate.parse(checkIn);
            LocalDate out = LocalDate.parse(checkOut);
            nights = (int) ChronoUnit.DAYS.between(in, out);
            if (nights <= 0) {
                System.out.println("Check-out must be after check-in.");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD.");
            return;
        }

        double total = nights * room.price;

        BookingNode booking = new BookingNode(bookingID, checkIn, checkOut,
                nights, total, null, room);
        GuestNode newGuest = new GuestNode(guestID, name, phone, ic, booking);
        booking.guest = newGuest;

        room.status = "Booked";

        if (head == null) {
            head = newGuest;
        } else {
            GuestNode current = head;
            while (current.next != null) current = current.next;
            current.next = newGuest;
        }
        System.out.println("Guest " + name + " booked room " + roomNo +
                           " for " + nights + " night(s). Total: RM" + total);
    }

    // ============================================
    // REMOVE GUEST (frees room)
    // ============================================
    public boolean removeGuest(String guestID) {
        if (head == null) {
            System.out.println("Guest list is empty.");
            return false;
        }

        if (head.guestID.equals(guestID)) {
            if (head.booking != null && head.booking.room != null) {
                head.booking.room.status = "Available";
            }
            head = head.next;
            System.out.println("Guest ID " + guestID + " removed. Room set to Available.");
            return true;
        }

        GuestNode current = head;
        while (current.next != null && !current.next.guestID.equals(guestID)) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Guest ID " + guestID + " not found.");
            return false;
        } else {
            if (current.next.booking != null && current.next.booking.room != null) {
                current.next.booking.room.status = "Available";
            }
            current.next = current.next.next;
            System.out.println("Guest ID " + guestID + " removed. Room set to Available.");
            return true;
        }
    }

    // ============================================
    // UPDATE GUEST / ROOM / DATES
    // ============================================
    public boolean updateGuest(String guestID, String newName, String newPhone,
                               String newRoomNo, String newCheckIn, String newCheckOut) {
        GuestNode current = head;
        while (current != null) {
            if (current.guestID.equals(guestID)) {
                current.name = newName;
                current.phone = newPhone;

                BookingNode b = current.booking;
                if (b == null) {
                    System.out.println("Guest ID " + guestID + " has no booking.");
                    return false;
                }

                int newNights;
                try {
                    LocalDate in = LocalDate.parse(newCheckIn);
                    LocalDate out = LocalDate.parse(newCheckOut);
                    newNights = (int) ChronoUnit.DAYS.between(in, out);
                    if (newNights <= 0) {
                        System.out.println("Check-out must be after check-in.");
                        return false;
                    }
                } catch (Exception e) {
                    System.out.println("Invalid date format. Use YYYY-MM-DD.");
                    return false;
                }

                RoomNode newRoom = b.room;
                if (!b.room.roomNo.equals(newRoomNo)) {
                    newRoom = findRoom(newRoomNo);
                    if (newRoom == null) {
                        System.out.println("New room " + newRoomNo + " does not exist.");
                        return false;
                    }
                    if (!newRoom.status.equalsIgnoreCase("Available")) {
                        System.out.println("New room " + newRoomNo + " is not available.");
                        return false;
                    }
                    b.room.status = "Available";
                    newRoom.status = "Booked";
                    b.room = newRoom;
                }

                b.checkInDate = newCheckIn;
                b.checkOutDate = newCheckOut;
                b.nights = newNights;
                b.total = newNights * newRoom.price;

                System.out.println("Guest ID " + guestID + " updated successfully.");
                System.out.println("New Dates: " + newCheckIn + " to " + newCheckOut +
                                   " (" + newNights + " night(s))");
                System.out.println("New Room: " + newRoom.roomNo +
                                   " | New Total: RM" + b.total);
                return true;
            }
            current = current.next;
        }
        System.out.println("Guest ID " + guestID + " not found.");
        return false;
    }

    // ============================================
    // DISPLAY GUESTS
    // ============================================
    public void displayGuests() {
        if (head == null) {
            System.out.println("No guest records available.");
            return;
        }
        System.out.println("\n--- GUEST / BOOKING / ROOM RECORDS ---");
        System.out.printf("%-8s %-18s %-14s %-10s %-10s %-12s %-12s %-6s %-10s\n",
                "GuestID", "Name", "Phone", "Booking", "RoomNo", "CheckIn", "CheckOut", "Nights", "Total(RM)");
        System.out.println("----------------------------------------------------------------------------------------------------------------------");
        GuestNode current = head;
        while (current != null) {
            BookingNode b = current.booking;
            System.out.printf("%-8s %-18s %-14s %-10s %-10s %-12s %-12s %-6d %-10.2f\n",
                    current.guestID,
                    current.name,
                    current.phone,
                    (b != null ? b.bookingID : "-"),
                    (b != null && b.room != null ? b.room.roomNo : "-"),
                    (b != null ? b.checkInDate : "-"),
                    (b != null ? b.checkOutDate : "-"),
                    (b != null ? b.nights : 0),
                    (b != null ? b.total : 0.0));
            current = current.next;
        }
    }
}