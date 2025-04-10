package fp.sales;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class Repository {

    private static final String FILE_PATH = "src/fp/sales/sales-data.csv";

    private DateTimeFormatter formatter = DateTimeFormatter
            .ofPattern("dd.MM.yyyy");

    public List<Entry> getEntries() {

        try {
            return Files.readAllLines(Paths.get(FILE_PATH)).stream()
                    .skip(1)
                    .map(line -> line.split("\t"))
                    .map(values -> {
                        int rowNo = Integer.parseInt(values[0].trim());
                        LocalDate date = LocalDate.parse(values[1].trim(), formatter);
                        String state = values[2].trim();
                        String productId = values[3].trim();
                        String category = values[4].trim();
                        double amount = Double.parseDouble(values[6].trim().replace(",", "."));

                        return new Entry(rowNo, productId, date, state, category, amount);
                    })
                    .collect(Collectors.toList());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}