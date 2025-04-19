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
            boolean recentOrder = lastOrderDate != null &&
                    lastOrderDate.plusMonths(1).isAfter(order.date());
            double multiplier = recentOrder ? 1.5 : 1.0;
            this.bonusPoints += (int)(order.total() * multiplier);
        }
        this.lastOrderDate = order.date();
    }

    @Override
    public String asString() {
        return "REGULAR;" + id + ";" + name + ";" + bonusPoints + ";" + lastOrderDate;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

}