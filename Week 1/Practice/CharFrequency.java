import java.util.Scanner;
public class CharFrequency {
    public static String[][] getFrequency(String s) {
        int[] freq = new int[256];
        int len = s.length();
        for (int i = 0; i < len; i++) freq[s.charAt(i)]++;
        boolean[] used = new boolean[256];
        int count = 0;
        for (int i = 0; i < len; i++) if (!used[s.charAt(i)]) { used[s.charAt(i)] = true; count++; }
        String[][] result = new String[count][2];
        int idx = 0;
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if (used[c]) {
                result[idx][0] = String.valueOf(c);
                result[idx][1] = String.valueOf(freq[c]);
                used[c] = false;
                idx++;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        String[][] freq = getFrequency(input);
        System.out.println("Char\tFreq");
        for (String[] row : freq) System.out.println(row[0] + "\t" + row[1]);
        sc.close();
    }
}
