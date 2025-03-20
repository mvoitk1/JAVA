package inheritance.analyser;

import java.time.LocalDate;
import java.util.List;

public final class EstonianTaxSalesAnalyser extends AbstractSalesAnalyser {

    public EstonianTaxSalesAnalyser(List<SalesRecord> records) {
        super(records);
    }

    @Override
    protected double getTaxRate(LocalDate date) {
        if (date.isAfter(LocalDate.of(2025, 6, 30))) {
            return 0.24;
        } else if (date.isAfter(LocalDate.of(2023, 12, 31))) {
            return 0.22;
        } else {
            return 0.20;
        }
    }
}