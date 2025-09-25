public class ColorSort {

    enum Color { red, green, blue }

    public static void reorder(Color[] balls) {
        int redCount = 0;
        int greenCount = 0;
        int blueCount = 0;

        for (Color color : balls) {
            switch (color) {
                case red:
                    redCount++;
                    break;
                case green:
                    greenCount++;
                    break;
                case blue:
                    blueCount++;
                    break;
            }
        }

        int index = 0;
        for (int i = 0; i < redCount; i++) {
            balls[index++] = Color.red;
        }
        for (int i = 0; i < greenCount; i++) {
            balls[index++] = Color.green;
        }
        for (int i = 0; i < blueCount; i++) {
            balls[index++] = Color.blue;
        }
    }
}