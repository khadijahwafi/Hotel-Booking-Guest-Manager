/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author User
 */
import java.util.Scanner;

public class MainStack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BookingStack historyStack = new BookingStack();

        int choice;
        do {
            System.out.println("\n==============================================");
            System.out.println("  CHECK-OUT HISTORY STACK MENU (SYAIRUL & LUTFI)");
            System.out.println("==============================================");
            System.out.println("1. Record Check-Out (Push Stack)");
            System.out.println("2. View Latest Record (Peek Stack)");
            System.out.println("3. Undo Last Record (Pop Stack)");
            System.out.println("4. Display All History");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Please enter a number only: ");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- RECORD CHECK-OUT (PUSH) ---");
                    System.out.print("Enter Booking ID: ");
                    String bookingID = input.nextLine();
                    System.out.print("Enter Guest Name: ");
                    String guestName = input.nextLine();
                    System.out.print("Enter Room Number: ");
                    String roomNo = input.nextLine();
                    System.out.print("Enter Total Amount: RM");
                    double total = input.nextDouble();
                    input.nextLine();

                    GuestNode guest = new GuestNode("N/A", guestName, "N/A", "N/A");
                    RoomNode room = new RoomNode(roomNo, "Standard", total, "Available");
                    BookingNode record = new BookingNode(bookingID, "N/A", "N/A",
                            0, total, guest, room);

                    historyStack.push(record);
                    break;

                case 2:
                    System.out.println("\n--- VIEW LATEST RECORD (PEEK) ---");
                    BookingNode latest = historyStack.peek();
                    if (latest == null) {
                        System.out.println("History stack is empty.");
                    } else {
                        System.out.println("Latest Record -> Booking ID: " + latest.bookingID);
                        System.out.println("Guest Name: " + latest.guest.name);
                        System.out.println("Room Number: " + latest.room.roomNo);
                        System.out.println("Total Amount: RM" + latest.total);
                    }
                    break;

                case 3:
                    System.out.println("\n--- UNDO LAST RECORD (POP) ---");
                    historyStack.pop();
                    break;

                case 4:
                    historyStack.displayStack();
                    break;

                case 0:
                    System.out.println("Exiting Stack Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        input.close();
    }
}