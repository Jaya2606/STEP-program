import java.util.*;
public class TextProcessor {
    // Clean and validate input
    public static String cleanInput(String input) {
        input = input.trim().replaceAll("\\s+", " ");
        String[] words = input.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                sb.append(Character.toUpperCase(word.charAt(0)));
                sb.append(word.substring(1).toLowerCase());
                sb.append(" ");
            }
        }
        return sb.toString().trim();
    }
    // Analyze text
    public static void analyzeText(String text) {
        String[] words = text.split("\\s+");
        int wordCount = words.length;
        int sentenceCount = text.split("[.!?]").length;
        int charCount = text.replaceAll("\\s", "").length();
        // Find longest word
        String longest = "";
        Map<Character, Integer> freq = new HashMap<>();
        for (String word : words) {
            if (word.length() > longest.length()) longest = word;
            for (char c : word.toCharArray()) {
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }
        }
        // Most common character
        char mostCommon = ' ';
        int maxFreq = 0;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > maxFreq) {
                mostCommon = entry.getKey();
                maxFreq = entry.getValue();
            }
        }
        System.out.println("Words: " + wordCount);
        System.out.println("Sentences: " + sentenceCount);
        System.out.println("Characters (no spaces): " + charCount);
        System.out.println("Longest word: " + longest);
        System.out.println("Most common character: " + mostCommon);
    }
    // Create word array and sort alphabetically
    public static String[] getWordsSorted(String text) {
        String cleaned = text.replaceAll("[^a-zA-Z ]", "");
        String[] words = cleaned.split("\\s+");
        Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
        return words;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== TEXT PROCESSOR ===");
        System.out.print("Enter a paragraph: ");
        String input = scanner.nextLine();
        String cleaned = cleanInput(input);
        System.out.println("\nCleaned text: " + cleaned);
        System.out.println("\n--- Analysis ---");
        analyzeText(cleaned);
        System.out.println("\nWords in alphabetical order:");
        String[] sortedWords = getWordsSorted(cleaned);
        for (String word : sortedWords) {
            System.out.println(word);
        }
        System.out.print("\nSearch for a word: ");
        String search = scanner.nextLine().trim();
        boolean found = Arrays.asList(sortedWords).contains(search);
        System.out.println("Found? " + found);
        scanner.close();
    }
}
