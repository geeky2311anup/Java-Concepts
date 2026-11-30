
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        // Store first-language and second-language mappings
        HashMap<String, String> language = new HashMap<>();

        for (int i = 0; i < m; i++) {
            String first = sc.next();
            String second = sc.next();

            language.put(first, second);
        }

        StringBuilder result = new StringBuilder();

        // Process each word of the lecture
        for (int i = 0; i < n; i++) {
            String word = sc.next();

            String translated = language.get(word);

            // Select the shorter word
            if (word.length() <= translated.length()) {
                result.append(word);
            } else {
                result.append(translated);
            }

            result.append(" ");
        }

        System.out.println(result);

        sc.close();
    }
}
