package exceptions.numbers;

import java.io.FileInputStream;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Properties;


public class NumberConverter {

    private final Properties properties = new Properties();

    public NumberConverter(String lang) {
        String filePath = "src/exceptions/numbers/numbers_"+ lang +".properties";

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


            int hundreds = number / 100;
            int tens = (number % 100) / 10;
            int teens = number % 10;
            int ones = number % 10;

            if (properties.containsKey(String.valueOf(number))) {
                result.append(properties.getProperty(String.valueOf(number)));
                return result.toString();
            }

            if (number == 100) {
                result.append(properties.getProperty(String.valueOf(hundreds)))
                        .append(properties.getProperty("hundred-before-delimiter"))
                        .append(properties.getProperty("hundred"));
                return result.toString();
            }

            if (number > 100) {
                result.append(properties.getProperty(String.valueOf(hundreds)))
                        .append(properties.getProperty("hundred-before-delimiter"))
                        .append(properties.getProperty("hundred"))
                        .append(properties.getProperty("hundred-after-delimiter"));
                if (properties.containsKey(String.valueOf(number - 100))) {
                    result.append(properties.getProperty(String.valueOf(number - 100)));
                }
                else if (number - 100 < 30) {
                            result.append(properties.getProperty(String.valueOf(teens)))
                            .append(properties.getProperty("teen"));
                }

            }

            if (number <= 19) {
                result.append(properties.getProperty(String.valueOf(teens)))
                        .append(properties.getProperty("teen"));
                return result.toString();
            }

            if (number < 100) {
                if (properties.containsKey(tens + "0")){
                    result.append(properties.getProperty(tens + "0"));
                    if (ones != 0){
                        result.append(properties.getProperty("tens-after-delimiter"))
                                .append(properties.getProperty(String.valueOf(ones)));

                    }
                    return result.toString();
                }
                result.append(properties.getProperty(String.valueOf(tens)))
                        .append(properties.getProperty("tens-suffix"));
                if (ones != 0){
                    result.append(properties.getProperty("tens-after-delimiter"))
                            .append(properties.getProperty(String.valueOf(ones)));
                }
                return result.toString();
            }

        return result.toString();
    }
}
