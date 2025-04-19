package poly.customer;

import java.time.LocalDate;

public final class RegularCustomer extends AbstractCustomer {

    private LocalDate lastOrderDate;

    public RegularCustomer(String id, String name, int bonusPoints, LocalDate lastOrderDate) {
        super(id, name, bonusPoints);
        this.lastOrderDate = lastOrderDate;
    }

    @Override
    public void collectBonusPointsFrom(Order order) {
        if (order.total() >= 100) {
            boolean recent = lastOrderDate != null && lastOrderDate.plusMonths(1).isAfter(order.date());
            double multiplier = recent ? 1.5 : 1.0;
            this.bonusPoints += Math.toIntExact(Math.round(order.total() * multiplier));
        }
        lastOrderDate = order.date();
    }

    @Override
    public String asString() {
        return "REGULAR;" + id + ";" + name + ";" + bonusPoints + ";" + lastOrderDate;
    }
}