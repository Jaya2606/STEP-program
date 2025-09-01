import java.util.Scanner;
import java.util.Arrays;

public class SplitTextNoSplit {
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

	// Compare two string arrays
	public static boolean compareArrays(String[] a, String[] b) {
		return Arrays.equals(a, b);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter text: ");
		String input = sc.nextLine();
		String[] custom = customSplit(input);
		String[] builtin = input.split(" ");
		System.out.println("Custom split: " + Arrays.toString(custom));
		System.out.println("Built-in split: " + Arrays.toString(builtin));
		System.out.println("Arrays equal? " + compareArrays(custom, builtin));
		sc.close();
	}
}
