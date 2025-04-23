package fp.averages;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;


public class Main {

    public static void main(String[] args) throws IOException {
        List<List<Integer>> rows = getData();
//        int count = 0;
//        int sum = 0;
//
//        for (List<Integer> row : rows) {
//            for (Integer number : row) {
//                sum += number;
//                count++;
//            }
//        }
//        System.out.println( sum / count);

        OptionalDouble average = rows.stream()
                .flatMap(row -> row.stream())
                .mapToInt(row -> row)
                .average();

        System.out.println(average.getAsDouble());

    }

    private static List<List<Integer>> getData() throws IOException {
        List<String> lines = Files.readAllLines(
                Path.of("src/fp/averages/data.csv"));

        return lines.stream()
                .map(line -> line.split(", "))
                .map(List::of)
                .map(Main::toNumberList)
                .toList();
    }

    private static List<Integer> toNumberList(List<String> numbers) {
        return numbers.stream().map(Integer::parseInt).toList();
    }

}
