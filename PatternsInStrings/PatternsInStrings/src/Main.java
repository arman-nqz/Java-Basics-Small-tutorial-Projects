import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        String sentence = "Keep a cool heap and a watchful eye, so one gets hurt as you pass by";

        Pattern pattern = Pattern.compile(" ");
        Stream<String> stream = pattern.splitAsStream(sentence);
        List<String> words = stream.toList();
        System.out.println("Words = " + words);
    }
}