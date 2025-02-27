package junit;

import java.util.Arrays;

public class Code {

    public static boolean isSpecial(int candidate) {
        return candidate % 11 <= 3;
    }

    public static int longestStreak(String inputString) {
        if (inputString == null || inputString.isEmpty()) {
            return 0;
        }
        int streak = 1;
        int currentStreak = 1;
        char[] chars = inputString.toCharArray();

        for (int i = 1; i < chars.length; i++) {
            if (chars[i] == chars[i - 1]) {
                currentStreak++;
            } else {
                streak = Math.max(streak, currentStreak);
                currentStreak = 1;
            }
        }

        return Math.max(streak, currentStreak);
    }


    public static Character mode(String inputString) {
        if (inputString == null || inputString.isEmpty()) {
            return null;
        }

        Character mode = null;
        int maxCount = 0;

        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            int count = getCharacterCount(inputString, c);

            if (count > maxCount) {
                mode = c;
                maxCount = count;
            }
        }

        return mode;
    }

    public static int getCharacterCount(String allCharacters, char targetCharacter) {
        int count = 0;
        for (int i = 0; i < allCharacters.length(); i++) {
            if (allCharacters.charAt(i) == targetCharacter) {
                count++;
            }
        }
        return count;
    }

    public static int[] removeDuplicates(int[] integers) {
        if (integers == null || integers.length == 0) {
            return new int[0];
        }

        int[] temp = new int[integers.length];
        int uniqueCount = 0;

        for (int integer : integers) {
            if (!contains(temp, uniqueCount, integer)) {
                temp[uniqueCount++] = integer;
            }
        }

        int[] result = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    private static boolean contains(int[] array, int size, int value) {
        for (int i = 0; i < size; i++) {
            if (array[i] == value) {
                return true;
            }
        }
        return false;
    }


    public static int sumIgnoringDuplicates(int[] integers) {
        if (integers == null || integers.length == 0) {
            return 0;
        }
        int[] values = removeDuplicates(integers);
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }

}
