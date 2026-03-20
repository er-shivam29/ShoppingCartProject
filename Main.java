package OnlineShoppingCart;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CartManager cart = new CartManager();

        while (true) {
            System.out.println("\n==== Shopping Cart Menu ====");
            System.out.println("1. Add Item");
            System.out.println("2. View Cart");
            System.out.println("3. Total Price");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    cart.showItems();
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    cart.addItem(name, qty);
                    break;

                case 2:
                    cart.viewCart();
                    break;

                case 3:
                    cart.calculateTotal();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
