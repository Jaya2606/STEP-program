import java.util.Scanner;
public class UniqueCharFrequency {
    public static int getLength(String s) {
        int count = 0;
        try { while (true) { s.charAt(count); count++; } } catch (Exception e) {}
        return count;
    }
    public static char[] findUnique(String s) {
        int len = getLength(s);
        char[] temp = new char[len];
        int idx = 0;
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            boolean unique = true;
            for (int j = 0; j < i; j++) {
                if (s.charAt(j) == c) { unique = false; break; }
            }
            if (unique) temp[idx++] = c;
        }
        char[] result = new char[idx];
        for (int i = 0; i < idx; i++) result[i] = temp[i];
        return result;
    }
    public static int[] getFrequency(String s, char[] unique) {
        int[] freq = new int[unique.length];
        for (int i = 0; i < unique.length; i++) {
            int count = 0;
            for (int j = 0; j < getLength(s); j++) {
                if (s.charAt(j) == unique[i]) count++;
            }
            freq[i] = count;
        }
        return freq;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        char[] unique = findUnique(input);
        int[] freq = getFrequency(input, unique);
        System.out.println("Char\tFreq");
        for (int i = 0; i < unique.length; i++) System.out.println(unique[i] + "\t" + freq[i]);
        sc.close();
    }
}
