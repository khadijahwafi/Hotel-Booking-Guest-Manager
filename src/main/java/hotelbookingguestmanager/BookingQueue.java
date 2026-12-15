/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author User
 */
public class BookingQueue {

    private class QueueNode {
        BookingNode booking;
        QueueNode next;

        public QueueNode(BookingNode booking) {
            this.booking = booking;
            this.next = null;
        }
    }

    private QueueNode front;
    private QueueNode rear;

    public BookingQueue() {
        front = null;
        rear = null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(BookingNode booking) {
        QueueNode newNode = new QueueNode(booking);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println("Guest added to waiting list!");
    }

    public BookingNode dequeue() {
        if (isEmpty()) {
            System.out.println("Waiting queue is empty!");
            return null;
        }

        BookingNode removedBooking = front.booking;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        return removedBooking;
    }

    public BookingNode peek() {
        if (isEmpty()) {
            return null;
        }
        return front.booking;
    }

    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("No guests in waiting list.");
            return;
        }

        QueueNode current = front;
        System.out.println("\n========== HOTEL WAITING QUEUE ==========");

        while (current != null) {
            BookingNode b = current.booking;
            System.out.println("Booking ID: " + b.bookingID);
            // Kita guna b.guest.name sebab relationship BookingNode -> GuestNode
            System.out.println("Guest Name: " + b.guest.name); 
            System.out.println("Check-in: " + b.checkInDate);
            System.out.println("Nights: " + b.nights);
            System.out.println("--------------------------------");
            current = current.next;
        }
    }

    public void assignNextGuest(RoomNode room) {
        if (isEmpty()) {
            System.out.println("No guests waiting for a room.");
            return;
        }

        if (room == null || !room.status.equalsIgnoreCase("Available")) {
            System.out.println("No available room!");
            return;
        }

        BookingNode booking = dequeue();
        booking.room = room;
        room.status = "Booked";

        System.out.println("\nRoom successfully assigned!");
        booking.displayBooking();
    }
}