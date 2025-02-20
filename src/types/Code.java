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
        System.out.println(squareDigits("a2cc4g"));
        System.out.println(mode("asdassd"));
        System.out.println(isIsolated(0, 0));
        System.out.println(isolatedSquareCount());
    }

    public static int sum(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static double average(int[] numbers) {
        if (numbers.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int number : numbers) {
            sum += number;
        }
        return sum / numbers.length;
    }

    public static Integer minimumElement(int[] integers) {
        if (integers.length == 0) {
            return null;
        }
        int min = integers[0]; // Min määratakse esimeseks elemendiks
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
        int count1 = 0;
        Character mode = null;
        for (char c : input.toCharArray()) {
            int count = 0;
            for (char ch : input.toCharArray()) { // Optimeeritud sisemine tsükkel
                if (c == ch) {
                    count++;
                }
            }
            if (count > count1) {
                mode = c;
                count1 = count;
            }
        }
        return mode;
    }

    public static String squareDigits(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder result = new StringBuilder();
        for (char ch : str.toCharArray()) {
            if (Character.isDigit(ch)) {
                int squared = (ch - '0') * (ch - '0');
                result.append(squared);
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static int isolatedSquareCount() {
        boolean[][] matrix = getSampleMatrix();
        int count = 0;

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[0].length; col++) {
                if (isIsolated(row, col)) {
                    count++;
                }
            }
        }
        return count;
    }

    public static boolean isIsolated(int row, int col) {
        boolean[][] matrix = getSampleMatrix();
        printMatrix(matrix);
        if (!matrix[row][col]) {
            return false;
        }

        int[] rowOffsets = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] colOffsets = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < 8; i++) {
            int newRow = row + rowOffsets[i];
            int newCol = col + colOffsets[i];
            if (newRow >= 0 && newRow < matrix.length && newCol >= 0 && newCol < matrix[0].length) {
                if (matrix[newRow][newCol]) {
                    return false;
                }
            }
        }
        return true;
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
