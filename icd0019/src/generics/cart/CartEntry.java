package generics.cart;

public class CartEntry<T extends CartItem> {
    public final T item;
    public Integer quantity;

    public CartEntry(T item, Integer quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("(%s, %s, %s)",
                item.id(), item.price(), quantity);
    }

    public T getItem() {
        return item;
    }

    public Integer getQuantity() {
        return quantity;
    }
}