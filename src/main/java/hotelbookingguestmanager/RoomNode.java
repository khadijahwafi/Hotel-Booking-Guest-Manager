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
    public String status;
    public RoomNode next;

    public RoomNode(String roomNo, String type, double price, String status) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.status = status;
        this.next = null;
    }

    public void displayRoom() {
        System.out.printf("%-8s %-12s RM%-10.2f %-12s\n", roomNo, type, price, status);
    }
}