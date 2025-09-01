import java.util.Scanner;
public class StringMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Ask user for their full name
        System.out.print("Enter your full name (first and last): ");
        String fullName = scanner.nextLine();
        // Ask for favorite programming language
        System.out.print("Enter your favorite programming language: ");
        String language = scanner.nextLine();
        // Ask for a sentence about programming experience
        System.out.print("Describe your programming experience: ");
        String sentence = scanner.nextLine();
        // Extract first and last name
        String[] nameParts = fullName.trim().split(" ");
        String firstName = nameParts.length > 0 ? nameParts[0] : "";
        String lastName = nameParts.length > 1 ? nameParts[nameParts.length-1] : "";
        // Count total characters in sentence (excluding spaces)
        int charCount = sentence.replace(" ","").length();
        // Convert language to uppercase
        String languageUpper = language.toUpperCase();
        // Display summary
        System.out.println("\n--- Summary ---");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Favorite Language: " + languageUpper);
        System.out.println("Sentence character count (no spaces): " + charCount);
        scanner.close();
    }
}
