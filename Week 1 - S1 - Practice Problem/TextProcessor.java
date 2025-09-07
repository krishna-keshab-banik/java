import java.util.*;

public class TextProcessor {

    // Clean input: remove extra spaces, convert to proper case
    public static String cleanInput(String input) {
        input = input.trim().replaceAll("\\s+", " ");
        String[] words = input.split(" ");
        StringBuilder cleaned = new StringBuilder();
        for (String word : words) {
            cleaned.append(Character.toUpperCase(word.charAt(0)))
                   .append(word.substring(1).toLowerCase())
                   .append(" ");
        }
        return cleaned.toString().trim();
    }

    // Analyze text
    public static void analyzeText(String text) {
        String[] words = text.split("\\s+");
        int wordCount = words.length;
        int charCount = text.replace(" ", "").length();
        int sentenceCount = text.split("[.!?]").length;

        // Find longest word
        String longest = "";
        for (String w : words) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }

        // Most common character
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.replace(" ", "").toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        char mostCommon = ' ';
        int maxFreq = 0;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > maxFreq) {
                mostCommon = entry.getKey();
                maxFreq = entry.getValue();
            }
        }

        // Display
        System.out.println("\n=== Text Analysis ===");
        System.out.println("Words: " + wordCount);
        System.out.println("Sentences: " + sentenceCount);
        System.out.println("Characters (no spaces): " + charCount);
        System.out.println("Longest Word: " + longest);
        System.out.println("Most Common Character: " + mostCommon);
    }

    // Get words sorted alphabetically
    public static String[] getWordsSorted(String text) {
        String[] words = text.replaceAll("[^a-zA-Z ]", "").split("\\s+");
        Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
        return words;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== TEXT PROCESSOR ===");
        System.out.print("Enter a paragraph: ");
        String input = scanner.nextLine();

        String cleaned = cleanInput(input);
        System.out.println("\nCleaned Text: " + cleaned);

        analyzeText(cleaned);

        String[] sortedWords = getWordsSorted(cleaned);
        System.out.println("\nWords (Alphabetical): " + Arrays.toString(sortedWords));

        // Search
        System.out.print("\nEnter a word to search: ");
        String search = scanner.nextLine();
        boolean found = Arrays.asList(sortedWords).contains(search);
        System.out.println("Word found? " + found);

        scanner.close();
    }
}
