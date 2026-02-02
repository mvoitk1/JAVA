package fp;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class Persons {

    private List<Person> persons = List.of(
            new Person(1, "Alice", 22),
            new Person(2, "Bob", 20),
            new Person(3, "Carol", 21));

    @Test
    public void findsPersonById() {
         Optional<Person> first = persons.stream()
                .filter(p -> p.id().equals(2))
                        .findFirst();

        System.out.println(first);
    }

    @Test
    public void removePersonById() {
        persons = persons.stream()
                .filter(p -> !p.id().equals(2))
                .toList();

        System.out.println(persons);
    }

    @Test
    public void findsPersonNames() {
        String result = persons.stream()
                .map(p -> p.name())
                .collect(Collectors.joining(", "));

        System.out.println(result);
    }

    @Test
    public void reverseSortedByAge() {
        List<Person> result = persons.stream()
                .sorted(Comparator.comparingInt(Person::age).reversed())
                .toList();
        System.out.println(result);
    }

}
