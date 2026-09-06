/*
 * A bookstore wants a simple program to manage inventory.
 */

import java.util.*;

class Book {

    String title;
    String author;
    double price;
    int qnty;

    void getData() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter title: ");
        title = sc.nextLine();

        System.out.print("Enter author: ");
        author = sc.nextLine();

        System.out.print("Enter price: ");
        price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        qnty = sc.nextInt();
    }

    double totalInventory() {

        double finalPrice = price;

        // If stock is below 10, increase price by 5%
        if (qnty < 10) {
            finalPrice = price + (price * 0.05);
        }

        return finalPrice * qnty;
    }

    void display() {

        System.out.println("\nBook Details");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + qnty);

        if (qnty < 10) {
            System.out.println("Status: Low Stock");
            System.out.println("Price after 5% increase: " + (price * 1.05));
        }

        System.out.println("Total Inventory Value: " + totalInventory());
    }
}

public class q5 {

    public static void main(String[] args) {

        Book b1 = new Book();

        b1.getData();
        b1.display();
    }
}