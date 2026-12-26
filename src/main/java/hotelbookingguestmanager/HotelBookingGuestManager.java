/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package hotelbookingguestmanager;

/**
 *
 * @author User
 */
import java.util.Scanner;

public class HotelBookingGuestManager {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Initialize Data Structures
        BookingQueue queue = new BookingQueue();         
        GuestLinkedList guestList = new GuestLinkedList(); 
        BookingStack historyStack = new BookingStack();   

        int choice;
        do {
            System.out.println("\n==============================================");
            System.out.println("      HOTEL BOOKING AND GUEST MANAGER");
            System.out.println("==============================================");
            System.out.println("--- GUEST LINKED LIST ---");
            System.out.println("1. Add New Guest");
            System.out.println("2. Remove Guest");
            System.out.println("3. Update Guest Info");
            System.out.println("4. Display All Guests");
            System.out.println("\n--- WAITING QUEUE  ---");
            System.out.println("5. Add Guest to Waiting List (Enqueue)");
            System.out.println("6. Assign Available Room (Dequeue)");
            System.out.println("7. View Next Guest in Line (Peek)");
            System.out.println("8. Display Waiting List (Display Queue)");
            System.out.println("\n--- HISTORY STACK ---");
            System.out.println("9. Record Check-out / Cancel (Push Stack)");
            System.out.println("10. View Latest Record (Peek Stack)");
            System.out.println("11. Undo Last Record (Pop Stack)");
            System.out.println("12. Display History (Display Stack)");
            System.out.println("\n--- SEARCHING ---");
            System.out.println("13. Search Guest by ID");
            System.out.println("14. Search Guest by Name");
            System.out.println("15. Search Booking by ID");
            System.out.println("16. Search Room by Number");
            System.out.println("\n17. Exit");
            System.out.println("==============================================");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Please enter a number only: ");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                
                // ==========================================
                // LINKED LIST OPERATIONS (SYAIRUL)
                // ==========================================
                case 1:
                    System.out.println("\n--- ADD NEW GUEST ---");
                    System.out.print("Enter Guest ID: ");
                    String id = input.nextLine();
                    System.out.print("Enter Name: ");
                    String name = input.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phone = input.nextLine();
                    System.out.print("Enter IC/Passport: ");
                    String ic = input.nextLine();
                    guestList.addGuest(id, name, phone, ic);
                    break;

                case 2:
                    System.out.println("\n--- REMOVE GUEST ---");
                    System.out.print("Enter Guest ID to remove: ");
                    String removeId = input.nextLine();
                    guestList.removeGuest(removeId);
                    break;

                case 3:
                    System.out.println("\n--- UPDATE GUEST INFO ---");
                    System.out.print("Enter Guest ID to update: ");
                    String updateId = input.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = input.nextLine();
                    System.out.print("Enter New Phone Number: ");
                    String newPhone = input.nextLine();
                    guestList.updateGuest(updateId, newPhone, newName);
                    break;

                case 4:
                    guestList.displayGuests();
                    break;

                // ==========================================
                // QUEUE OPERATIONS (LUTFI)
                // ==========================================
                case 5:
                    System.out.println("\n--- ADD GUEST TO WAITING LIST (ENQUEUE) ---");
                    System.out.print("Enter Booking ID: ");
                    String bookingID = input.nextLine();
                    System.out.print("Enter Guest ID: ");
                    String guestID = input.nextLine();
                    System.out.print("Enter Guest Name: ");
                    String guestNameQueue = input.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phoneQueue = input.nextLine();
                    System.out.print("Enter IC/Passport: ");
                    String icQueue = input.nextLine();
                    System.out.print("Enter Check-in Date: ");
                    String checkIn = input.nextLine();
                    System.out.print("Enter Check-out Date: ");
                    String checkOut = input.nextLine();
                    System.out.print("Enter Number of Nights: ");
                    int nights = input.nextInt();
                    System.out.print("Enter Total Price: RM");
                    double total = input.nextDouble();
                    input.nextLine();

                    GuestNode guest = new GuestNode(guestID, guestNameQueue, phoneQueue, icQueue);
                    BookingNode booking = new BookingNode(bookingID, checkIn, checkOut, nights, total, guest, null);
                    
                    queue.enqueue(booking);
                    break;

                case 6:
                    System.out.println("\n--- ASSIGN AVAILABLE ROOM (DEQUEUE) ---");
                    if (queue.isEmpty()) {
                        System.out.println("No guests waiting for rooms.");
                    } else {
                        BookingNode firstGuest = queue.peek();
                        System.out.println("\nNext guest waiting:");
                        System.out.println("Guest Name: " + firstGuest.guest.name);
                        System.out.print("\nIs a room available? (Y/N): ");
                        String answer = input.nextLine();

                        if (answer.equalsIgnoreCase("Y")) {
                            System.out.print("Enter Room Number: ");
                            String roomNo = input.nextLine();
                            System.out.print("Enter Room Type: ");
                            String type = input.nextLine();
                            System.out.print("Enter Room Price: RM");
                            double price = input.nextDouble();
                            input.nextLine();

                            BookingNode assignedBooking = queue.dequeue();
                            RoomNode room = new RoomNode(roomNo, type, price, "Booked");
                            assignedBooking.room = room;

                            System.out.println("\nRoom successfully assigned!");
                            assignedBooking.displayBooking();
                        } else {
                            System.out.println("\nNo available room. Guest remains in queue.");
                        }
                    }
                    break;

                case 7:
                    System.out.println("\n--- NEXT GUEST (PEEK) ---");
                    BookingNode nextGuest = queue.peek();
                    if (nextGuest == null) {
                        System.out.println("Waiting list is empty.");
                    } else {
                        System.out.println("Next Guest: " + nextGuest.guest.name);
                        System.out.println("Booking ID: " + nextGuest.bookingID);
                    }
                    break;

                case 8:
                    queue.displayQueue();
                    break;

                // ==========================================
                // STACK OPERATIONS (SYAIRUL & LUTFI)
                // ==========================================
                case 9:
                    System.out.println("\n--- RECORD CHECK-OUT / CANCEL (PUSH) ---");
                    System.out.print("Enter Booking ID: ");
                    String coBookingID = input.nextLine();
                    System.out.print("Enter Guest Name: ");
                    String coGuestName = input.nextLine();
                    System.out.print("Enter Room Number: ");
                    String coRoomNo = input.nextLine();
                    System.out.print("Enter Total Amount: RM");
                    double coTotal = input.nextDouble();
                    input.nextLine();

                    // Kita cipta GuestNode dan RoomNode sementara untuk simpan dalam stack
                    GuestNode coGuest = new GuestNode("N/A", coGuestName, "N/A", "N/A");
                    RoomNode coRoom = new RoomNode(coRoomNo, "Standard", coTotal, "Checked-Out");
                    BookingNode historyRecord = new BookingNode(coBookingID, "N/A", "N/A", 0, coTotal, coGuest, coRoom);
                    
                    historyStack.push(historyRecord);
                    break;

                case 10:
                    System.out.println("\n--- VIEW LATEST RECORD (PEEK) ---");
                    BookingNode latest = historyStack.peek();
                    if (latest == null) {
                        System.out.println("History stack is empty.");
                    } else {
                        System.out.println("Latest Record -> Booking ID: " + latest.bookingID);
                        System.out.println("Guest Name: " + latest.guest.name);
                        System.out.println("Total Amount: RM" + latest.total);
                    }
                    break;

                case 11:
                    System.out.println("\n--- UNDO LAST RECORD (POP) ---");
                    historyStack.pop();
                    break;

                case 12:
                    historyStack.displayStack();
                    break;
                    
                // ==========================================
                // SEARCHING (KHADIJAH)
                // ==========================================
                case 13:
                    Searching.SearchGuestID(guestList, input);
                    break;
                    
                case 14:
                    Searching.SearchGuestName(guestList, input);
                    break;
                    
                case 15:
                    Searching.SearchBooking(queue, input);
                    break;
                    
                case 16:
                    Searching.SearchRoom(queue, input);
                    break;

                // ==========================================
                // EXIT
                // ==========================================
                case 17:
                    System.out.println("\nThank you for using the system!");
                    break;

                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }

        } while (choice != 17);

        input.close();
    }
}