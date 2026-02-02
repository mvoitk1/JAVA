package exceptions.numbers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.as;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NumberConverterTests {

    @Test
    public void selectingMissingLanguageThrows() {
        assertThrows(MissingLanguageFileException.class,
                () -> new NumberConverter("ru"));
    }

    @Test
    public void selectingBrokenLanguageFileThrows() {
        assertThrows(BrokenLanguageFileException.class,
                () -> new NumberConverter("fr"));
    }

    @Test
    public void missingEssentialTranslationThrows() {
        assertThrows(MissingTranslationException.class,
                () -> new NumberConverter("es").numberInWords(1));

        assertThrows(MissingTranslationException.class,
                () -> new NumberConverter("es").numberInWords(2));

        assertThrows(MissingTranslationException.class,
                () -> new NumberConverter("es").numberInWords(3));
    }

    @Test
    public void canConvertNumbersToEnglish() {
        NumberConverter converter = new NumberConverter("en");

        System.out.println((110 % 100) / 10);
        System.out.println(110 % 100);
        System.out.println(110 % 10);
        System.out.println(5000000 / 1000);
        System.out.println(500000);

        assertThat(converter.numberInWords(0)).isEqualTo("zero");

        assertThat(converter.numberInWords(100)).isEqualTo("one hundred");

        //assertThat(converter.numberInWords(201)).isEqualTo("two hundred one");

        assertThat(converter.numberInWords(1)).isEqualTo("one");

        assertThat(converter.numberInWords(60)).isEqualTo("sixty");

        assertThat(converter.numberInWords(13)).isEqualTo("thirteen");

        assertThat(converter.numberInWords(14)).isEqualTo("fourteen");

        assertThat(converter.numberInWords(80)).isEqualTo("eighty");

        assertThat(converter.numberInWords(90)).isEqualTo("ninety");

        assertThat(converter.numberInWords(23)).isEqualTo("twenty-three");

        assertThat(converter.numberInWords(123)).isEqualTo("one hundred twenty-three");
    }

    @Test
    public void canConvertNumbersUpTo130ToEnglish() {
        assertCanConvertNumbersUpTo("en");
    }

    @Test
    public void canConvertNumbersUpTo130ToEstonian() {
         assertCanConvertNumbersUpTo("et");
    }

    @Test
    public void canConvertNumbersUpTo130ToCustomLanguage() {
        assertCanConvertNumbersUpTo("cu");
    }

    private void assertCanConvertNumbersUpTo(String lang) {
        for (int i = 0; i <= 130; i++) {
            String numberInWords = new NumberConverter(lang).numberInWords(i);

            assertThat(numberInWords).isEqualTo(getExpected(lang, i));
        }
    }

    private String getExpected(String lang, int index) {
        List<String> strings = map.get(lang);

        if (strings == null) {
            throw new RuntimeException("unexpected language: " + lang);
        }

        if (index < 0 || index >= strings.size()) {
            throw new RuntimeException("no test data for number: " + index);
        }

        return strings.get(index);
    }

    private final Map<String, List<String>> map = new HashMap<>();

    @BeforeEach
    public void setUp() throws IOException {
        String template = "src/exceptions/numbers/expected-%s.txt";

        map.put("en", getAllLines(template, "en"));
        map.put("et", getAllLines(template, "et"));
        map.put("cu", getAllLines(template, "cu"));
    }

    private static List<String> getAllLines(String template, String lang) throws IOException {
        return Files.readAllLines(Paths.get(String.format(template, lang)),
                StandardCharsets.ISO_8859_1);
    }

    @Test
    public void tester() {
        NumberConverter converter = new NumberConverter("et");
        System.out.println(converter);
    }

    @Test
    public void canConvertToEstonian() {
        NumberConverter converter = new NumberConverter("et");

        assertThat(converter.numberInWords(0)).isEqualTo("null");

        assertThat(converter.numberInWords(999)).isEqualTo("üheksasada üheksakümmend üheksa");

        assertThat(converter.numberInWords(1000)).isEqualTo("üks tuhat");

        assertThat(converter.numberInWords(1099)).isEqualTo("üks tuhat ükssada");

        assertThat(converter.numberInWords(1100000)).isEqualTo("üks tuhat ükssada");
    }

}
