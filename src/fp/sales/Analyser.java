package fp.sales;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Analyser {

    private final Repository repository;

    private final AccountingService accountingService;

    public Analyser(Repository repository,
                    AccountingService accountingService) {
        this.repository = repository;
        this.accountingService = accountingService;
    }

    public Double getTotalSales() {

        return repository.getEntries().stream()
                .mapToDouble(Entry::amount)
                .sum();
    }

    public Double getSalesByCategory(String category) {

        return repository.getEntries().stream()
                .filter(e -> e.category().equals(category))
                .mapToDouble(Entry::amount)
                .sum();
    }

    public Double getSalesBetween(LocalDate start, LocalDate end) {

       return repository.getEntries().stream()
                .filter(e -> e.date().isAfter(start)|| e.date().isEqual(start))
                .filter(e -> e.date().isBefore(end)|| e.date().isEqual(end))
                .mapToDouble(Entry::amount)
                .sum();
    }

    public String mostExpensiveItems() {

        return repository.getEntries()
                .stream()
                .sorted(Comparator.comparing(Entry::amount).reversed()
                        .thenComparing(Entry::productId))
                .limit(3)
                .map(Entry::productId)
                .sorted()
                        .collect(Collectors.joining(", "));
    }

    public String statesWithBiggestSales() {

        return repository.getEntries().stream()
                .collect(Collectors.groupingBy(
                        Entry::state,
                        Collectors.summingDouble(Entry::amount)
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .limit(3)
                .collect(Collectors.joining(", "));
    }

    public String findMostProfitableItems() {
        Map<String, Double> marginCache = new HashMap<>();

        return repository.getEntries().stream()
                .collect(Collectors.groupingBy(
                        Entry::productId,
                        Collectors.summingDouble(entry -> {
                            String productId = entry.productId();
                            double margin = marginCache.computeIfAbsent(
                                    productId,
                                    accountingService::getProfitMargin
                            );
                            return entry.amount() * margin;
                        })
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.joining(", "));

    }

    public List<Entry> getAllRecordsPaged(int pageNumber, int pageSize) {
        return repository.getEntries().stream()
                .sorted(Comparator.comparing(Entry::date))
                .skip((long) pageNumber * pageSize)
                .limit(pageSize)
                .toList();
    }

    public List<String> getCategoryList() {
        // only needed for icd0019app

        return List.of();
    }

    public int getRecordCount() {
        // only needed for icd0019app

        return 0;
    }

}
