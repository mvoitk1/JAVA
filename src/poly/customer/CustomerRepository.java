package poly.customer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerRepository {

    private static final String FILE_PATH = "src/poly/customer/data.txt";
    private List<AbstractCustomer> customers;

    public CustomerRepository() {
        loadCustomers();
    }

    private void loadCustomers() {
        customers = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Path.of(FILE_PATH));
            for (String line : lines) {
                String[] parts = line.split(";");
                switch (parts[0]) {
                    case "GOLD" -> customers.add(new GoldCustomer(parts[1], parts[2], Integer.parseInt(parts[3])));
                    case "REGULAR" -> customers.add(new RegularCustomer(parts[1], parts[2], Integer.parseInt(parts[3]), LocalDate.parse(parts[4])));
                    default -> throw new RuntimeException("Unknown customer type: " + parts[0]);
                }//asd
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading file", e);
        }
    }

    public Optional<AbstractCustomer> getCustomerById(String id) {
        return customers.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public void remove(String id) {
        customers.removeIf(c -> c.getId().equals(id));
        saveAll();
    }

    public void save(AbstractCustomer customer) {
        getCustomerById(customer.getId()).ifPresentOrElse(
                old -> {
                    customers.remove(old);
                    customers.add(customer);
                },
                () -> customers.add(customer)
        );
        saveAll();
    }

    private void saveAll() {
        try {
            List<String> lines = customers.stream().map(AbstractCustomer::asString).toList();
            Files.write(Path.of(FILE_PATH), lines);
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file", e);
        }
    }

    public int getCustomerCount() {
        return customers.size();
    }

    public List<AbstractCustomer> getAllPaged(int pageNumber, int pageSize) {
        return List.of(); // only needed for icd0019app project
    }
}
