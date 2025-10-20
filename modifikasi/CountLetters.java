// ****************************************************************
// CountLetters.java
//
// Reads a word from the user and prints the number of occurrences of
// each letter in the word. (Modified version)
// ****************************************************************
import java.util.Scanner;

public class CountLetters {
    public static void main(String[] args) {
        int[] counts = new int[26];
        Scanner scan = new Scanner(System.in);

        // Get the word from the user
        System.out.print("Enter a line of text: ");
        String word = scan.nextLine();

        // Convert the word to all uppercase
        word = word.toUpperCase();

        // Count the frequency of each letter in the string
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            try {
                // This line will cause an exception if 'ch' is not a letter
                counts[ch - 'A']++;
            } catch (ArrayIndexOutOfBoundsException e) {
                // If an exception occurs, it means the character is not a letter.
                // Print a message to inform the user.
                System.out.println("'" + ch + "' is not a letter.");
            }
        }

        // Print the frequencies
        System.out.println();
        System.out.println("Letter frequencies:");
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] != 0) {
                System.out.println((char)(i + 'A') + ": " + counts[i]);
            }
        }
        
        scan.close(); // Menutup scanner
    }
}