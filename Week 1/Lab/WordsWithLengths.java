import java.util.Scanner;

public class WordsWithLengths {
	// Find length without using length()
	public static int getLength(String s) {
		int count = 0;
		try { while (true) { s.charAt(count); count++; } } catch (Exception e) {}
		return count;
	}

	// Split string into words using charAt
	public static String[] customSplit(String s) {
		int len = getLength(s);
		int wordCount = 1;
		for (int i = 0; i < len; i++) if (s.charAt(i) == ' ') wordCount++;
		int[] spaceIdx = new int[wordCount+1];
		int idx = 0;
		spaceIdx[idx++] = -1;
		for (int i = 0; i < len; i++) if (s.charAt(i) == ' ') spaceIdx[idx++] = i;
		spaceIdx[idx] = len;
		String[] words = new String[wordCount];
		for (int i = 0; i < wordCount; i++) words[i] = s.substring(spaceIdx[i]+1, spaceIdx[i+1]);
		return words;
	}

	// Get word lengths
	public static String[][] wordsWithLengths(String[] words) {
		String[][] result = new String[words.length][2];
		for (int i = 0; i < words.length; i++) {
			result[i][0] = words[i];
			result[i][1] = String.valueOf(getLength(words[i]));
		}
		return result;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter text: ");
		String input = sc.nextLine();
		String[] words = customSplit(input);
		String[][] table = wordsWithLengths(words);
		System.out.println("Word\tLength");
		for (String[] row : table) System.out.println(row[0] + "\t" + Integer.parseInt(row[1]));
		sc.close();
	}
}
