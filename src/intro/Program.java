package intro;

public class Program {

    public static void main(String[] args) {

        int integer = asInteger("11001101");
        System.out.println(integer); // 205
    }

    public static String asBinaryString(int input) {
        String result = "";
        while (input > 0) {
            if (input % 2 == 1) {
                result += "1";
            } else {
                result += "0";
            }
            input /= 2;
        }
        return reversed(result);
    }

    private static String reversed(String input) {
         String result = "";
         for (int i = 0; i < input.length(); i++) {
             result = input.charAt(i) + result;
         }
         return result;
    }

    public static int asInteger(String input  ) {
        int result = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '1') {
                result += pow(2, input.length() - i - 1 );
            }
        }
        return result;
    }

    private static int pow(int arg, int power) {
        // Java has Math.pow() but this time write your own implementation.
        int result = 1;
        for (int i = 0; i < power; i++) {
            result *= arg;
        }
        return result ;
    }
}
