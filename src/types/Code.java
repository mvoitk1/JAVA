package types;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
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
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];

        }

        return sum;
    }

    public static double average(int[] numbers) {
        double average = 0.0;
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            average += numbers[i];
            count += 1;
        }
        return average / count;
    }

    public static Integer minimumElement(int[] integers) {
        int min = 0;
        if (integers.length == 0) {
            return null;
        }
        for (int i = 0; i < integers.length; i++) {
            if (integers[i] < min) {
                min = integers[i];
            }
        }
        return min;
    }

    public static String asString(int[] elements) {
        String output = "" + elements[0];
        for (int i = 1; i < elements.length; i++) {
            output += ", " + elements[i];

        }
        return output;
    }

    public static Character mode(String input) {
        return null;
    }

    public static String squareDigits(String s) {
        return "";
    }

    public static int isolatedSquareCount() {
        boolean[][] matrix = getSampleMatrix();

        int isolatedCount = 0;

        // count isolates squares here

        return isolatedCount;
    }

    public static boolean isIsolated(int row, int col) {
        boolean[][] matrix = getSampleMatrix();

        printMatrix(matrix);

        return false;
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
