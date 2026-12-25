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

public class BookingQueue {

    // ============================================
    // QUEUE NODE
    // ============================================
    public class QueueNode {

        public GuestNode guest;
        public String requestedRoomNo;
        public QueueNode next;

        public QueueNode(GuestNode guest, String requestedRoomNo) {
            this.guest = guest;
            this.requestedRoomNo = requestedRoomNo;
            this.next = null;
        }
    }

    // ============================================
    // QUEUE VARIABLES
    // ============================================
    public QueueNode front;
    public QueueNode rear;

    public int size;

    // Shared GuestLinkedList object
    public GuestLinkedList hotel;

    // ============================================
    // CONSTRUCTOR
    // ============================================
    public BookingQueue(GuestLinkedList hotel) {

        this.hotel = hotel;

        front = null;
        rear = null;
        size = 0;
    }

    // ============================================
    // CHECK WHETHER QUEUE IS EMPTY
    // ============================================

    public boolean isEmpty() {
        return front == null;
    }

    // ============================================
    // GET QUEUE SIZE
    // ============================================
    public int getSize() {
        return size;
    }

    // ============================================
    // ENQUEUE
    // ADD GUEST TO WAITING QUEUE
    // ============================================
    public void enqueue(String guestID,
                        String name,
                        String phone,
                        String icPassport,
                        String bookingID,
                        String checkIn,
                        String checkOut,
                        String roomNo) {

        // Check whether guest already registered
        if (hotel.findGuest(guestID) != null) {
            System.out.println("Guest already registered.");
            return;
        }

        // Check duplicate guest in waiting queue
        QueueNode check = front;

        while (check != null) {

            if (check.guest.guestID.equals(guestID)) {
                System.out.println("Guest already in waiting queue.");
                return;
            }

            check = check.next;
        }

        // Check whether requested room exists
        RoomNode room = hotel.findRoom(roomNo);

        if (room == null) {
            System.out.println("Room does not exist.");
            return;
        }

        // Validate booking dates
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

        // Create booking node
        BookingNode booking = new BookingNode(
            bookingID,
            checkIn,
            checkOut,
            nights,
            0.0,
            null,
            null
        );

        // Create guest node using linkedlist constructor
        GuestNode guest = new GuestNode(
            guestID,
            name,
            phone,
            icPassport,
            booking
        );

        // Connect guest and booking
        booking.guest = guest;

        // Create queue node
        QueueNode newNode = new QueueNode(guest, roomNo);

        // Insert into queue
    // ENQUEUE: add booking to waiting queue
    public void enqueue(BookingNode booking) {
        QueueNode newNode = new QueueNode(booking);
        if (isEmpty()) {

            front = newNode;
            rear = newNode;

        } else {

            rear.next = newNode;
            rear = newNode;
        }

        size++;

        System.out.println("\nGuest successfully added to waiting queue.");
        System.out.println("Guest ID: " + guestID);
        System.out.println("Guest Name: " + name);
        System.out.println("Requested Room: " + roomNo);
    }

    // ============================================
    // DEQUEUE
    // PROCESS FIRST WAITING BOOKING
    // ============================================

    public boolean dequeue() {

    // DEQUEUE: remove first booking
    public BookingNode dequeue() {
        if (isEmpty()) {

            System.out.println("Waiting queue is empty.");
            return false;
        }

        QueueNode current = front;

        GuestNode guest = current.guest;
        BookingNode booking = guest.booking;

        // Find room from linked list
        RoomNode room = hotel.findRoom(current.requestedRoomNo);

        // Check room availability
        if (room == null ||
            !room.status.equalsIgnoreCase("Available")) {

            System.out.println("\nRequested room is not available.");
            System.out.println("Guest remains in waiting queue.");

            return false;
        }

        // Assign room to booking
        booking.room = room;

        // Connect guest and booking
        booking.guest = guest;

        // Calculate total booking price
        booking.total = booking.nights * room.price;

        // Update room status
        room.status = "Booked";

        // Register guest in linked list
        hotel.addGuestRecord(guest);

        // Remove first guest from queue
        BookingNode removedBooking = front.booking;
        front = front.next;
        if (front == null) {
            rear = null;
        }

        size--;

        System.out.println("\nBooking successfully processed!");
        System.out.println("Guest Name: " + guest.name);
        System.out.println("Booking ID: " + booking.bookingID);
        System.out.println("Room Number: " + room.roomNo);
        System.out.println("Total Price: RM" + booking.total);

        return true;
    }

    // ============================================
    // PEEK
    // VIEW FIRST WAITING GUEST
    // ============================================
    public GuestNode peek() {

    // PEEK: view first guest
    public BookingNode peek() {
        if (isEmpty()) {

            System.out.println("Waiting queue is empty.");
            return null;
        }

        System.out.println("\n--- NEXT WAITING GUEST ---");

        front.guest.displayGuest();

        System.out.println(
            "Booking ID: " + front.guest.booking.bookingID
        );

        System.out.println(
            "Requested Room: " + front.requestedRoomNo
        );

        return front.guest;
    }

    // ============================================
    // DISPLAY QUEUE
    // ============================================
    // DISPLAY: show waiting queue
    public void displayQueue() {

        if (isEmpty()) {

            System.out.println("Waiting queue is empty.");
            return;
        }

        System.out.println("\n--- BOOKING WAITING QUEUE ---");

        System.out.println("Total Waiting Guests: " + size);

        QueueNode current = front;

        int position = 1;

        while (current != null) {

            GuestNode guest = current.guest;
            BookingNode booking = guest.booking;

            System.out.println("\nQueue Position: " + position);

            System.out.println("Guest ID: " + guest.guestID);
            System.out.println("Guest Name: " + guest.name);
            System.out.println("Phone: " + guest.phone);

            System.out.println("Booking ID: " + booking.bookingID);

            System.out.println(
                "Requested Room: " + current.requestedRoomNo
            );

            System.out.println("Check-in: " + booking.checkInDate);
            System.out.println("Check-out: " + booking.checkOutDate);
            System.out.println("Nights: " + booking.nights);

        QueueNode current = front;
        System.out.println("\n========== HOTEL WAITING QUEUE ==========");
        while (current != null) {
            BookingNode b = current.booking;
            System.out.println("Booking ID: " + b.bookingID);
            System.out.println("Guest Name: " + b.guest.name);
            System.out.println("Check-in: " + b.checkInDate);
            System.out.println("Nights: " + b.nights);
            System.out.println("--------------------------------");
            current = current.next;
            position++;
        }
    }

    // ============================================
    // CANCEL BOOKING
    // REMOVE GUEST FROM WAITING QUEUE
    // ============================================
    public boolean cancelBooking(String guestID) {

        if (isEmpty()) {

            System.out.println("Waiting queue is empty.");
            return false;
        }

        QueueNode current = front;
        QueueNode previous = null;

        while (current != null) {

            if (current.guest.guestID.equals(guestID)) {

                if (previous == null) {

                    front = current.next;

                } else {

                    previous.next = current.next;
                }

                if (current == rear) {
                    rear = previous;
                }

                size--;

                if (front == null) {
                    rear = null;
                }

                System.out.println(
                    "Waiting booking cancelled successfully."
                );

                System.out.println("Guest ID: " + guestID);

                return true;
            }

            previous = current;
            current = current.next;
        }

        System.out.println("Guest not found in waiting queue.");

        return false;
    }
}
}
