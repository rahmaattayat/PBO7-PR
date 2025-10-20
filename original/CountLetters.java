// ****************************************************************
// CountLetters.java
//
// Reads a word from the user and prints the number of occurrences of
// each letter in the word.
// ****************************************************************
import java.util.Scanner;

public class CountLetters {
    public static void main(String[] args) {
        int[] counts = new int[26];
        Scanner scan = new Scanner(System.in);

        // Get the word from the user
        System.out.print("Enter a single word (letras only, please): ");
        String word = scan.nextLine();

        // Convert the word to all uppercase
        word = word.toUpperCase();

        // Count the frequency of each letter in the string
        for (int i = 0; i < word.length(); i++) {
            counts[word.charAt(i) - 'A']++;
        }

        // Print the frequencies
        System.out.println();
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] != 0) {
                System.out.println((char)(i + 'A') + ": " + counts[i]);
            }
        }
        scan.close();
    }
}