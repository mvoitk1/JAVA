package inheritance.analyser;

import java.time.LocalDate;
import java.util.List;

public final class FinnishSalesAnalyser extends AbstractSalesAnalyser {

    public FinnishSalesAnalyser(List<SalesRecord> records) {
        super(records);
    }

    @Override
    protected double getTaxRate(LocalDate date) {
        if (date.isAfter(LocalDate.of(2024, 8, 31))) {
            return 0.255;
        } else if (date.isAfter(LocalDate.of(2012, 12, 31))) {
            return 0.24;
        } else if (date.isAfter(LocalDate.of(2010, 6, 30))) {
            return 0.23;
        } else {
            return 0.22;
        }
    }
}