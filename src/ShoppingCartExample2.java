
import components.map.Map;

/**
 * Demonstrates the use of multiple shopping carts at a grocery store.
 *
 * @author Frank Antalocy
 */
public final class ShoppingCartExample2 {

    /**
     * Private constructor to prevent instantiation.
     */
    private ShoppingCartExample2() {
    }

    /**
     * Main method.
     *
     * @param args
     *            command-line arguments
     */
    public static void main(String[] args) {

        ShoppingCart cart1 = new ShoppingCart1L();
        ShoppingCart cart2 = new ShoppingCart1L();

        // Add items to the first customer's cart
        cart1.addItem("apple", 1.50);
        cart1.addItem("apple", 1.50);
        cart1.addItem("milk", 3.00);

        // Add items to the second customer's cart
        cart2.addItem("bread", 2.50);
        cart2.addItem("apple", 1.50);
        cart2.addItem("eggs", 4.00);

        // Display both shopping carts
        System.out.println("Customer 1: " + cart1);
        System.out.println("Customer 2: " + cart2);

        // Compare the total prices
        System.out.println("Customer 1 total: $" + cart1.totalPrice());
        System.out.println("Customer 2 total: $" + cart2.totalPrice());

        if (cart1.totalPrice() > cart2.totalPrice()) {
            System.out.println("Customer 1 is spending more.");
        } else if (cart1.totalPrice() < cart2.totalPrice()) {
            System.out.println("Customer 2 is spending more.");
        } else {
            System.out.println("Both customers are spending the same.");
        }

        // Check whether the carts are equal
        System.out.println("Identical carts: " + cart1.equals(cart2));

        // Combine the carts for a single checkout
        while (cart2.size() > 0) {
            Map.Pair<String, ShoppingCart.Item> pair = cart2.removeAnyItem();

            int i = 0;
            while (i < pair.value().getQuantity()) {
                cart1.addItem(pair.key(), pair.value().getPrice());
                i++;
            }
        }

        // Display the combined shopping cart
        System.out.println("Combined cart: " + cart1);
        System.out.println("Combined quantity: " + cart1.size());
        System.out.println("Combined total: $" + cart1.totalPrice());
        System.out.println("Customer 2 cart empty: " + cart2.isEmpty());
    }
}
