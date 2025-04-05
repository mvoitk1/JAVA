package generics.cart;

import java.util.*;
import java.util.stream.Collectors;

public class ShoppingCart<T extends CartItem> {

    private final Map<String, CartEntry<T>> entries = new LinkedHashMap<>();

    private final List<Double> discounts = new ArrayList<>();

    private String appliedCoupon = null;

    private final Map<String, Double> couponToDiscount = Map.of(
            "Sale5", 5.0,
            "Sale8", 8.0,
            "Sale10", 10.0);

    public void add(T item) {
        String id = item.id();

        if (entries.containsKey(id)) {
            CartEntry<T> existingEntry = entries.get(id);
            CartEntry<T> updatedEntry = new CartEntry<>(item, existingEntry.quantity + 1);
            entries.put(id, updatedEntry);
        } else {
            entries.put(id, new CartEntry<>(item, 1));
        }
    }

    public void removeById(String id) {
        entries.remove(id);
    }

    public Double getTotal() {
        double total = entries.values().stream()
                .mapToDouble(entry -> entry.getItem().price() * entry.getQuantity())
                .sum();

        for (Double discount : discounts) {
            total *= (1 - discount / 100);

        }

        return total;
    }

    public List<CartEntry<T>> getContents() {
        return new ArrayList<>(entries.values());
    }
    // a

    public void increaseQuantity(String id) {
        if (entries.containsKey(id)) {
            CartEntry<T> entry = entries.get(id);
            entry.quantity++;
        }

    }

    public void applyDiscountPercentage(Double discount) {
        discounts.add(discount);
    }

    public boolean applyCoupon(String coupon) {
        if (couponToDiscount.containsKey(coupon)) {
            appliedCoupon = coupon;
            return true;
        }
        return false;
    }

    public Double getTotalDiscount() {
        double factor = 1.0;

        for (Double discount : discounts) {
            factor *= (1 - discount / 100);
        }

        if (appliedCoupon != null) {
            factor *= (1 - couponToDiscount.get(appliedCoupon) / 100);
        }

        return 100.0 - (factor * 100);
    }

    public void removeLastDiscount() {
        if (!discounts.isEmpty()) {
            discounts.removeLast();
        }
    }

    public void addAll(Collection<? extends T> items) {
        items.forEach(this::add);
    }

    @Override
    public String toString() {
        return entries.values().stream()
                .map(CartEntry::toString)
                .collect(Collectors.joining(", "));
    }

}
