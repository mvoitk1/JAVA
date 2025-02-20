package types;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Random;

public class Code {

    public static void main(String[] args) {
        System.out.println("Isolated squares count: " + isolatedSquareCount());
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
        int min = integers[0];
        for (int integer : integers) {
            if (integer < min) {
                min = integer;
            }
        }
        return min;
    }

    public static String asString(int[] elements) {
        if (elements.length == 0) {
            return "";
        }
        StringBuilder output = new StringBuilder("" + elements[0]);
        for (int i = 1; i < elements.length; i++) {
            output.append(", ").append(elements[i]);
        }
        return output.toString();
    }

    public static Character mode(String input) {
        int maxCount = 0;
        Character mode = null;
        for (char c : input.toCharArray()) {
            int count = 0;
            for (char ch : input.toCharArray()) {
                if (c == ch) {
                    count++;
                }
            }
            if (count > maxCount) {
                mode = c;
                maxCount = count;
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

        int rowIndex = 0;
        for (boolean[] row : matrix) {
            int colIndex = 0;
            for (boolean cell : row) {
                if (isIsolated(matrix, rowIndex, colIndex)) {
                    count++;
                }
                colIndex++;
            }
            rowIndex++;
        }
        return count;
    }

    public static boolean isIsolated(boolean[][] matrix, int row, int col) {
        if (!matrix[row][col]) {
            return false;
        }

        int[] rowOffsets = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] colOffsets = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < 8; i++) {
            int newRow = row + rowOffsets[i];
            int newCol = col + colOffsets[i];

            if (newRow >= 0 && newRow < matrix.length && newCol >= 0 && newCol < matrix[0].length && matrix[newRow][newCol]) {
                return false;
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
            int colIndex = 0;
            for (boolean cell : row) {
                row[colIndex] = r.nextInt(5) < 2;
                colIndex++;
            }
        }
        return matrix;
    }

    public static boolean containsTrueCell(boolean[][] matrix) {
        for (boolean[] row : matrix) {
            for (boolean cell : row) {
                if (cell) {
                    return true; // Early return to reduce complexity
                }
            }
        }
        return false;
    }

    public static int[] findFirstTrueCell(boolean[][] matrix) {
        for (int rowIndex = 0; rowIndex < matrix.length; rowIndex++) {
            for (int colIndex = 0; colIndex < matrix[rowIndex].length; colIndex++) {
                if (matrix[rowIndex][colIndex]) {
                    return new int[]{rowIndex, colIndex}; // Early return
                }
            }
        }
        return new int[]{-1, -1}; // Indicates not found
    }

    public static BigDecimal getBigDecimalValue() {
        return new BigDecimal("0.1"); // Corrected to use String literal
    }

    public static int getCount(int[] arr) {
        return arr.length; // Removed unnecessary local variable
    }
}