package types;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Code {

    public static void main(String[] args) {
        System.out.println(sum(new int[]{1, 2, 3})); // Expected: 6
        System.out.println(average(new int[]{1, 2})); // Expected: 1.5

        int count = isolatedSquareCount();
        System.out.println("Number of isolated squares = " + count);
    }

    public static int sum(int[] numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    public static double average(int[] numbers) {
        if (numbers.length == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return Double.valueOf(sum) / numbers.length;
    }

    public static Integer minimumElement(int[] integers) {
        if (integers.length == 0) {
            return null;
        }
        int min = integers[0];
        for (int i = 1; i < integers.length; i++) {
            if (integers[i] < min) {
                min = integers[i];
            }
        }
        return min;
    }

    public static String asString(int[] elements) {
        if (elements.length == 0) {
            return "";
        }
        String result = Integer.toString(elements[0]);
        for (int i = 1; i < elements.length; i++) {
            result += ", " + elements[i];
        }
        return result;
    }

    public static Character mode(String input) {
        if (input.isEmpty()) {
            return null;
        }
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : input.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        Character mostFrequent = null;
        int maxCount = 0;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (mostFrequent == null || entry.getValue() > maxCount) {
                mostFrequent = entry.getKey();
                maxCount = entry.getValue();
            }
        }
        return mostFrequent;
    }

    public static String squareDigits(String s) {
        char[] chars = s.toCharArray();
        String result = "";
        for (char c : chars) {
            if (Character.isDigit(c)) {
                int digit = Integer.parseInt(Character.toString(c));
                int squared = digit * digit;
                result += squared;
            } else {
                result += c;
            }
        }
        return result;
    }

    public static int isolatedSquareCount() {
        boolean[][] matrix = getSampleMatrix();

        int isolatedCount = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (isIsolated(i, j)) {
                    isolatedCount++;
                }
            }
        }
        return isolatedCount;
    }
    public static boolean isIsolated(int row, int col) {
        boolean[][] matrix = getSampleMatrix();

        int[] offsets = {-1, 0, 1};

        for (int dr : offsets) {
            for (int dc : offsets) {
                if (dr == 0 && dc == 0) {
                    continue;
                }
                int r = row + dr;
                int c = col + dc;
                if (r >= 0 && r < matrix.length && c >= 0 && c < matrix[r].length) {
                    if (matrix[r][c]) {
                        return false;
                    }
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
                row[i] = (r.nextInt(5) < 2);
            }
        }
        return matrix;
    }
}