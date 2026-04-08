import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class StringProcessor {

    public static void processStrings(List<String> words,
                                      Predicate<String> predicate,
                                      Function<String, String> function,
                                      Consumer<String> consumer) {
        for (String word : words) {
            if (predicate.test(word)) {
                String processed = function.apply(word);
                consumer.accept(processed);
            }
        }
    }

    public static void main(String[] args) {
        List<String> words = Arrays.asList("nom", "programchlal", "java");

        Predicate<String> predicate = word -> word.length() > 5;

        Function<String, String> function = word -> new StringBuilder(word).reverse().toString();

        Consumer<String> consumer = word -> System.out.println("GARSHIL: " + word.toUpperCase());

        processStrings(words, predicate, function, consumer);
    }
}