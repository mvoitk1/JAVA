package types;

import java.util.Arrays;
import java.util.Random;

public class Code {

    public static void main(String[] args) {

        int[] numbers = {1, 3, -2, 9};

        System.out.println(sum(numbers)); // 11
        System.out.println(average(numbers));
        System.out.println(minimumElement(numbers));
        System.out.println(asString(numbers));
    }

    public static int sum(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;

        }

        return sum;
    }

    public static double average(int[] numbers) {
        double average = 0.0;
        int count = 0;
        for (int number : numbers) {
            average += number;
            count += 1;
        }
        return average / count;
    }

    public static Integer minimumElement(int[] integers) {
        int min = 0;
        if (integers.length == 0) {
            return null;
        }
        for (int integer : integers) {
            if (integer < min) {
                min = integer;
            }
        }
        return min;
    }

    public static String asString(int[] elements) {
        StringBuilder output = new StringBuilder("" + elements[0]);
        for (int i = 1; i < elements.length; i++) {
            output.append(", ").append(elements[i]);

        }
        return output.toString();
    }

    public static Character mode(String input) {

        return input.charAt(0);
    }

    public static String squareDigits(String s) {
        return s;
    }

    public static int isolatedSquareCount() {
        boolean[][] matrix = getSampleMatrix();

        // count isolates squares here

        return matrix.length;
    }

    public static boolean isIsolated(int row, int col) {
        boolean[][] matrix = getSampleMatrix();

        printMatrix(matrix);

        return row * col == matrix.length;
    }

    private static void printMatrix(boolean[][] matrix) {
        for (boolean[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    private static boolean[][] getSampleMatrix() {
        boolean[][] matrix = new boolean[10][10];

        Random r = new Random(5);
        for (boolean[] row : matrix) {
            for (int i = 0; i < row.length; i++) {
                row[i] = r.nextInt(5) < 2;
            }
        }

        return matrix;
    }
}
