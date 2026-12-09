import components.map.Map;
import components.standard.Standard;

/**
 * Kernal interface for a shopping cart component that stores items and
 * calculates the total price.
 */
public interface ShoppingCartKernel extends Standard<ShoppingCart> {

    /**
     * Adds an item to this shopping cart.
     *
     * @param item
     *            the name of the item
     * @param price
     *            the price of the item
     * @updates this
     * @requires price >= 0 and if item is already in this, it has the same
     *           price as the previous time it was added
     * @ensures this = #this + one occurence of item
     */
    void addItem(String item, double price);

    /**
     * Removes one occurence of item from this shopping cart.
     *
     * @param item
     *            the name of an item.
     * @updates this
     * @requires item is in this
     * @ensures this = #this minus one occurence of item
     */
    void removeItem(String item);

    /**
     * Returns the size of this shopping cart.
     *
     * @return the size of the shopping cart
     * @ensures size = the number of items in this
     */
    int size();

    /**
     * Returns the price of this shopping cart item.
     *
     * @param item
     *            the name of the item
     * @return the price of item
     * @requires item is in this
     * @ensures getPrice = the price of item in this
     */
    double getPrice(String item);

    /**
     * Returns whether this shopping cart has item.
     *
     * @param item
     *            the name of the item
     * @return true if this shopping cart has item @ hasItem = item is in this
     */
    boolean hasItem(String item);

    /**
     * Removes and returns any item from this shopping cart, including all
     * occurences.
     *
     * @return any item from this
     * @updates this
     * @requires this is not empty
     * @ensures this = #this with all occurences of an item removed
     */
    Map.Pair<String, ShoppingCart.Item> removeAnyItem();

}
