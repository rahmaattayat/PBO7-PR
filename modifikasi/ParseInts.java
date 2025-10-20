// ****************************************************************
// ParseInts.java
//
// Reads a line of text and prints the sum of the integers in the line.
// (Modified version)
// ****************************************************************
import java.util.Scanner;

public class ParseInts {
    public static void main(String[] args) {
        int val, sum = 0;
        Scanner scan = new Scanner(System.in);
        String line;

        System.out.println("Enter a line of text:");
        line = scan.nextLine();
        Scanner scanLine = new Scanner(line);

        while (scanLine.hasNext()) {
            try {
                // Try to parse the next token as an integer
                val = Integer.parseInt(scanLine.next());
                sum += val;
            } catch (NumberFormatException e) {
                // If a NumberFormatException occurs, do nothing.
                // This effectively ignores the non-integer token.
            }
        }
        System.out.println("The sum of the integers on this line is " + sum);

        scan.close(); // Menutup scanner utama
        scanLine.close(); // Menutup scanner baris
    }
}