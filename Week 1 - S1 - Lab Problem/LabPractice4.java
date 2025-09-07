import java.util.*;

public class LabPractice4 {
    public static String[] splitManual(String text) {
        return text.trim().split("\\s+");
    }

    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = sc.nextLine();

        String[] words = splitManual(input);

        String shortest = words[0], longest = words[0];
        for (String w : words) {
            if (findLength(w) < findLength(shortest)) shortest = w;
            if (findLength(w) > findLength(longest)) longest = w;
        }

        System.out.println("Shortest: " + shortest);
        System.out.println("Longest: " + longest);

        sc.close();
    }
}

