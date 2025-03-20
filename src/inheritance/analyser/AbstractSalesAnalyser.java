package inheritance.analyser;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public sealed abstract class AbstractSalesAnalyser permits EstonianTaxSalesAnalyser, FinnishSalesAnalyser, TaxFreeSalesAnalyser {

    protected final List<SalesRecord> records;

    protected AbstractSalesAnalyser(List<SalesRecord> records) {
        this.records = records;
    }

    public Double getTotalSales() {
        double total = 0.0;
        for (SalesRecord record : records) {
            total += calculateSaleWithoutTax(record);
        }
        return total;
    }

    public Double getTotalSalesByProductId(String id) {
        double total = 0.0;
        for (SalesRecord record : records) {
            if (record.productId().equals(id)) {
                total += calculateSaleWithoutTax(record);
            }
        }
        return total;
    }

    public List<String> getTop3PopularItems() {
        Map<String, Integer> itemsSoldCount = new HashMap<>();

        for (SalesRecord record : records) {
            String productId = record.productId();
            int itemsSold = record.itemsSold();

            if (itemsSoldCount.containsKey(productId)) {
                itemsSoldCount.put(productId, itemsSoldCount.get(productId) + itemsSold);
            } else {
                itemsSoldCount.put(productId, itemsSold);
            }
        }

        List<String> result = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            String mostPopular = null;
            int maxSold = -1;

            for (Map.Entry<String, Integer> entry : itemsSoldCount.entrySet()) {
                if (entry.getValue() > maxSold) {
                    mostPopular = entry.getKey();
                    maxSold = entry.getValue();
                }
            }

            if (mostPopular != null) {
                result.add(mostPopular);
                itemsSoldCount.remove(mostPopular);
            } else {
                break;
            }
        }

        return result;
    }

    public Double getLargestTotalSalesAmountForSingleItem() {
        Map<String, Double> totalSalesByProduct = new HashMap<>();

        for (SalesRecord record : records) {
            String productId = record.productId();
            double saleWithoutTax = calculateSaleWithoutTax(record);

            if (totalSalesByProduct.containsKey(productId)) {
                totalSalesByProduct.put(productId, totalSalesByProduct.get(productId) + saleWithoutTax);
            } else {
                totalSalesByProduct.put(productId, saleWithoutTax);
            }
        }

        double maxSales = 0.0;

        for (Double salesAmount : totalSalesByProduct.values()) {
            if (salesAmount > maxSales) {
                maxSales = salesAmount;
            }
        }

        return maxSales;
    }

    private double calculateSaleWithoutTax(SalesRecord record) {
        double grossSale = record.productPrice() * record.itemsSold();
        double taxRate = getTaxRate(record.date());
        return grossSale / (1 + taxRate);
    }

    protected abstract double getTaxRate(LocalDate date);
}