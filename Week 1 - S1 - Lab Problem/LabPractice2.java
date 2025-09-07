// File: S1 - Java String - Practice Problem - Problem 2
import java.util.Scanner;

public class LabPractice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter full name: ");
        String fullName = sc.nextLine();
        System.out.print("Enter favorite language: ");
        String language = sc.nextLine();
        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();

        String[] parts = fullName.split(" ");
        String firstName = parts[0];
        String lastName = parts.length > 1 ? parts[1] : "";

        int charCount = sentence.replace(" ", "").length();
        String langUpper = language.toUpperCase();

        System.out.println("\nSummary:");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Language (Upper): " + langUpper);
        System.out.println("Sentence Characters: " + charCount);

        sc.close();
    }
}
