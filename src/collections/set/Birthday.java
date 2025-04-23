package collections.set;

import org.junit.jupiter.api.Test;

import java.util.*;


public class Birthday {

    @Test
    public void runCode() {
        int sum = 0;
        for (int i = 0; i < 1000; i++) {
             sum += getGroupSize();
        }
        System.out.println(sum / 1000);


    }

    private static int getGroupSize() {
        Random r = new Random();

        int randomDayOfYear = r.nextInt(365);

        Set<Integer> covered = new HashSet<>();

        while (!covered.contains(randomDayOfYear)) {

            covered.add(randomDayOfYear);

            randomDayOfYear = r.nextInt(365);

        }
        return covered.size();
    }

}
