package exceptions.numbers;

import java.io.FileInputStream;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Properties;


public class NumberConverter {

    private final Properties properties = new Properties();

    public NumberConverter(String lang) {
        String filePath = "src/exceptions/numbers/numbers_" + lang + ".properties";

        try (FileInputStream is = new FileInputStream(filePath)) {

            InputStreamReader reader = new InputStreamReader(
                    is, StandardCharsets.ISO_8859_1);

            properties.load(reader);
            if (properties.isEmpty()) {
                throw new MissingTranslationException(lang);
            }
        } catch (FileNotFoundException e) {
            throw new MissingLanguageFileException(lang, e);
        } catch (IllegalArgumentException e) {
            throw new BrokenLanguageFileException(lang, e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String numberInWords(Integer number) {

        StringBuilder result = new StringBuilder();

        int thousand = number / 1000;
        int thousands = number / 1000;
        int hundreds = number / 100;
        int tens = number % 100;
        int teens = number % 100 / 10 * 10;
        int secondnr = number % 100 / 10;
        int ones = number % 10;

        if (properties.containsKey(String.valueOf(number))) {
            result.append(properties.getProperty(String.valueOf(number)));
            return result.toString();
        }

        if (number == 0) {
            result.append(properties.getProperty(String.valueOf(number)));
        }
        if (number >= 1000) {
            getThousand(result, thousand, thousands);
            number /= 100;
        }

        if (number >= 100 && number <= 999) {
            getHundreds(result, hundreds, secondnr, ones);
        }

        if (secondnr > 1) {
            getTens(result, tens, teens, ones, secondnr);
        }

        if (secondnr == 1) {
            getTeens(result, tens, ones);
            return result.toString();
        }

        if (ones != 0) {
            getOnes(result, ones);
        }



    return result.toString();
    }

    private void getHundreds(StringBuilder result, int hundreds, int secondnr, int ones) {

        result.append(properties.getProperty(String.valueOf(hundreds)))
                .append(properties.getProperty("hundred-before-delimiter"))
                .append(properties.getProperty("hundred"));
        if (secondnr != 0 || ones != 0) {
            result.append(properties.getProperty("hundred-after-delimiter"));
        }
    }

    private void getTens(StringBuilder result, int tens, int teens, int ones, int secondnr) {

        if (properties.containsKey(String.valueOf(tens))) {
            result.append(properties.getProperty(String.valueOf(tens)));
            if (ones != 0) {
                result.append(properties.getProperty("tens-after-delimiter"));
            }
            return;
        }

        if (properties.containsKey(String.valueOf(teens))) {
            result.append(properties.getProperty(String.valueOf(teens)));
            if (ones != 0) {
                result.append(properties.getProperty("tens-after-delimiter"));
            }
            return;
        }

        result.append(properties.getProperty(String.valueOf(secondnr)))
                .append(properties.getProperty("tens-suffix"));
        if (ones != 0) {
            result.append(properties.getProperty("tens-after-delimiter"));
        }
    }

    private void getTeens(StringBuilder result, int tens, int ones) {

        if (properties.containsKey(String.valueOf(tens))) {
            result.append(properties.getProperty(String.valueOf(tens)));
            return;
        }

        result.append(properties.getProperty(String.valueOf(ones)))
                .append(properties.getProperty("teen"));
    }

    private void getOnes(StringBuilder result, int ones) {

        if (properties.containsKey(String.valueOf(ones))) {
            result.append(properties.getProperty(String.valueOf(ones)));
        }
    }

    private void getThousand(StringBuilder result, int thousand, int thousands) {

        if (thousands >= 10) {
            result.append(properties.getProperty("thousand-before-delimiter"));
        }

        if (properties.containsKey(String.valueOf(thousand))) {
                    result.append(properties.getProperty(String.valueOf(thousand)))
                    .append(properties.getProperty("thousand-after-delimiter"))
                    .append(properties.getProperty("thousand"));
        }

    }
}



