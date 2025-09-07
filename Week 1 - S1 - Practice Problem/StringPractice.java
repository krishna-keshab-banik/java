public class StringPractice {
    public static void main(String[] args) {
        // Declare a string
        String str = "Java Programming";

        // 1. Find the string length
        System.out.println("Length: " + str.length());

        // 2. Character at index 2
        System.out.println("Character at index 2: " + str.charAt(2));

        // 3. Substring from index 3 to 7
        System.out.println("Substring (3 to 7): " + str.substring(3, 7));

        // 4. Convert to uppercase
        System.out.println("Uppercase: " + str.toUpperCase());

        // 5. Replace 'a' with 'o'
        System.out.println("Replace 'a' with 'o': " + str.replace('a', 'o'));

        // 6. Check if string contains "Java"
        System.out.println("Contains 'Java'? " + str.contains("Java"));
    }
}
