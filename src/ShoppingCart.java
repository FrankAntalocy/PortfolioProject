
/**
 * Interface for a shopping cart component that provides secondary methods
 * secondary methods for managing items and calculating price.
 *
 * @author Frank Antalocy
 */
public interface ShoppingCart extends ShoppingCartKernel {

    /**
     * Represents an item with a price and quantity.
     */
    interface Item {

        /**
         * Returns the price of the item.
         *
         * @return the price of the item
         * @ensures getPrice = the price of this
         */
        double getPrice();

        /**
         * Returns the quantity of the item.
         *
         * @return the quantity of the item
         * @ensures getQuantity = the quantity of this
         */
        int getQuantity();

        /**
         * Updates the quantity of the item.
         *
         * @param quantity
         *            the new quantity
         * @updates this
         * @requires quantity > 0
         * @ensures the quantity of this = quantity and the price of this = the
         *          price of #this
         */
        void setQuantity(int quantity);
    }

    /**
     * Checks whether this shopping cart is empty.
     *
     * @return true if empty
     * @ensures isEmpty = (size of this = 0)
     */
    boolean isEmpty();

    /**
     * Returns the quantity of an item of this.
     *
     * @param name
     *            the name of the item
     * @return the quantity of the item
     * @ensures getQuantity = number of occurences of name in this
     */
    int getQuantity(String name);

    /**
     * Returns the price of all items in this.
     *
     * @return the total price
     * @ensures totalPrice = the sum of all of the prices of all item occurences
     *          in this.
     */
    double totalPrice();

    /**
     * Returns the price of the cheapest item of this.
     *
     * @return the price of the smallest item
     * @requires this is not empty
     * @ensures getSmallest = the minimum item price of this
     */
    double getSmallest();

    /**
     * Returns the price of the most expensive item of this.
     *
     * @return the price of the most expensive item
     * @requires this is not empty
     * @ensures getLargest = the largest item price of this
     */
    double getLargest();
}
