/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelbookingguestmanager;

/**
 *
 * @author ADmin
 */
public class RoomNode {
    public String roomNo;
    public String type;
    public double price;
    public String status; // Available / Booked

    // Pointer to the next room node
    public RoomNode next;

    public RoomNode(String roomNo, String type, double price, String status) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.status = status;
        this.next = null;
    }

    public void displayRoom() {
        System.out.println("Room Number: " + roomNo);
        System.out.println("Room Type: " + type);
        System.out.println("Room Price: RM" + price);
        System.out.println("Room Status: " + status);
    }
}