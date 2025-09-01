import java.util.Scanner;

public class ShortestLongestWord {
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

	// Find shortest and longest word
	public static int[] findShortestLongest(String[][] table) {
		int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
		int minIdx = -1, maxIdx = -1;
		for (int i = 0; i < table.length; i++) {
			int len = Integer.parseInt(table[i][1]);
			if (len < min) { min = len; minIdx = i; }
			if (len > max) { max = len; maxIdx = i; }
		}
		return new int[]{minIdx, maxIdx};
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter text: ");
		String input = sc.nextLine();
		String[] words = customSplit(input);
		String[][] table = wordsWithLengths(words);
		int[] idxs = findShortestLongest(table);
		System.out.println("Shortest word: " + table[idxs[0]][0]);
		System.out.println("Longest word: " + table[idxs[1]][0]);
		sc.close();
	}
}
