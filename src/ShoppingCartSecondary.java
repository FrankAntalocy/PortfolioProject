import components.map.Map;
import components.map.Map1L;

/**
 * Abstract class that implements the secondary methods of the ShoppingCart
 * component using its kernel methods.
 *
 * @author Frank Antalocy
 */
public abstract class ShoppingCartSecondary implements ShoppingCart {

    /**
     * Checks whether this shopping cart is empty.
     *
     * @return true if empty
     * @ensures isEmpty = (size of this = 0)
     */
    @Override
    public final boolean isEmpty() {
        return this.size() == 0;
    }

    /**
     * Returns the quantity of an item of this.
     *
     * @param item
     *            the name of the item
     * @return the quantity of the item
     * @ensures getQuantity = number of occurences of name in this
     */
    @Override
    public final int getQuantity(String item) {
        int count = 0;
        if (this.hasItem(item)) {
            double price = this.getPrice(item);
            while (this.hasItem(item)) {
                this.removeItem(item);
                count++;
            }
            for (int i = 0; i < count; i++) {
                this.addItem(item, price);
            }
        }
        return count;
    }

    /**
     * Returns the price of all items in this.
     *
     * @return the total price
     * @ensures totalPrice = the sum of all of the prices of all item occurences
     *          in this.
     */
    @Override
    public final double totalPrice() {
        double total = 0.0;
        Map<String, Item> temp = new Map1L<String, Item>();

        while (this.size() > 0) {
            Map.Pair<String, Item> pair = this.removeAnyItem();
            total += pair.value().getPrice() * pair.value().getQuantity();
            temp.add(pair.key(), pair.value());
        }
        while (temp.size() > 0) {
            Map.Pair<String, Item> pair = temp.removeAny();
            for (int i = 0; i < pair.value().getQuantity(); i++) {
                this.addItem(pair.key(), pair.value().getQuantity());
            }
        }
        return total;
    }

    /**
     * Returns the price of the cheapest item of this.
     *
     * @return the price of the smallest item
     * @requires this is not empty
     * @ensures getSmallest = the minimum item price of this
     */
    @Override
    public final double getSmallest() {
        double smallest = Double.MAX_VALUE;
        Map<String, Item> temp = new Map1L<String, Item>();
        while (this.size() > 0) {
            Map.Pair<String, Item> pair = this.removeAnyItem();
            if (pair.value().getPrice() < smallest) {
                smallest = pair.value().getPrice();
            }
            temp.add(pair.key(), pair.value());
        }
        while (temp.size() > 0) {
            Map.Pair<String, Item> pair = temp.removeAny();
            for (int i = 0; i < pair.value().getQuantity(); i++) {
                this.addItem(pair.key(), pair.value().getPrice());
            }
        }
        return smallest;
    }

    /**
     * Returns the price of the most expensive item of this.
     *
     * @return the price of the most expensive item
     * @requires this is not empty
     * @ensures getLargest = the largest item price of this
     */
    @Override
    public final double getLargest() {
        double largest = -Double.MAX_VALUE;
        Map<String, Item> temp = new Map1L<String, Item>();
        while (this.size() > 0) {
            Map.Pair<String, Item> pair = this.removeAnyItem();
            if (pair.value().getPrice() > largest) {
                largest = pair.value().getPrice();
            }
            temp.add(pair.key(), pair.value());
        }
        while (temp.size() > 0) {
            Map.Pair<String, Item> pair = temp.removeAny();
            for (int i = 0; i < pair.value().getQuantity(); i++) {
                this.addItem(pair.key(), pair.value().getPrice());
            }
        }
        return largest;
    }

    /**
     * Checks whether two shopping carts are equal.
     *
     * @param obj
     *            the object being compared to this
     * @return true if the shopping carts are equal
     * @ensures equals = (obj is a ShoppingCart with the same items, prices, and
     *          quantities as this)
     */
    @Override
    public final boolean equals(Object obj) {
        boolean equal = false;

        if (obj == this) {
            equal = true;
        } else if (obj instanceof ShoppingCart) {
            ShoppingCart other = (ShoppingCart) obj;

            if (this.size() == other.size()) {
                equal = true;

                ShoppingCart temp = this.newInstance();

                while (this.size() > 0) {
                    Map.Pair<String, Item> pair = this.removeAnyItem();

                    String item = pair.key();
                    double price = pair.value().getPrice();
                    int quantity = pair.value().getQuantity();

                    if (!other.hasItem(item)) {
                        equal = false;
                    } else if (other.getPrice(item) != price) {
                        equal = false;
                    } else if (other.getQuantity(item) != quantity) {
                        equal = false;
                    }

                    int i = 0;
                    while (i < quantity) {
                        temp.addItem(item, price);
                        i++;
                    }
                }

                this.transferFrom(temp);
            }
        }
        return equal;
    }

    /**
     * Returns a string representation of this shopping cart.
     *
     * @return the string representation of this
     * @ensures toString contains the name, price, and quantity of every item in
     *          this
     */
    @Override
    public final String toString() {
        String result = "[";
        ShoppingCart temp = this.newInstance();

        while (this.size() > 0) {
            Map.Pair<String, Item> pair = this.removeAnyItem();

            String item = pair.key();
            double price = pair.value().getPrice();
            int quantity = pair.value().getQuantity();

            result += item + ": $" + price + ", Quantity: " + quantity;

            if (this.size() > 0) {
                result += "; ";
            }

            int i = 0;
            while (i < quantity) {
                temp.addItem(item, price);
                i++;
            }
        }

        this.transferFrom(temp);

        result += "]";

        return result;
    }

    /**
     * Returns the hash code of this shopping cart.
     *
     * @return the hash code of this
     * @ensures equal shopping carts have equal hash codes
     */
    @Override
    public final int hashCode() {
        int hash = 0;
        ShoppingCart temp = this.newInstance();

        while (this.size() > 0) {
            Map.Pair<String, Item> pair = this.removeAnyItem();

            String item = pair.key();
            double price = pair.value().getPrice();
            int quantity = pair.value().getQuantity();

            hash += item.hashCode();
            hash += (int) (price * 100);
            hash += quantity;

            int i = 0;
            while (i < quantity) {
                temp.addItem(item, price);
                i++;
            }
        }
        this.transferFrom(temp);
        return hash;
    }
}
