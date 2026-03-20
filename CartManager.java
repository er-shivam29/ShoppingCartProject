package OnlineShoppingCart;

import java.util.ArrayList;
import java.util.HashMap;

public class CartManager {
    private HashMap<String, Double> priceList = new HashMap<>();
    private HashMap<String, Integer> cartMap = new HashMap<>();
    private ArrayList<Item> cartList = new ArrayList<>();

    public CartManager() {
        // Initialize items
        priceList.put("Apple", 50.0);
        priceList.put("Banana", 20.0);
        priceList.put("Milk", 60.0);
        priceList.put("Bread", 40.0);
    }

    public void showItems() {
        System.out.println("Available items: " + priceList.keySet());
    }

    public void addItem(String name, int qty) {
        if (!priceList.containsKey(name)) {
            System.out.println("Item not available!");
            return;
        }

        cartMap.put(name, cartMap.getOrDefault(name, 0) + qty);

        // Update list
        cartList.clear();
        for (String item : cartMap.keySet()) {
            cartList.add(new Item(item, cartMap.get(item), priceList.get(item)));
        }

        System.out.println("Item added successfully!");
    }

    public void viewCart() {
        if (cartList.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.println("\n--- Cart Items ---");
        for (Item item : cartList) {
            System.out.println(item.name + " | Qty: " + item.quantity + " | Price: " + item.price);
        }
    }

    public void calculateTotal() {
        double total = 0;

        for (Item item : cartList) {
            total += item.getTotalPrice();
        }

        System.out.println("Total Price = ₹" + total);
    }
}
