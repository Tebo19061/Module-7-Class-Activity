import java.util.Scanner;

public class CountSpaces2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a quote: ");
        String quote = input.nextLine();

        int spaceCount = 0;

        // Loop through quote
        for(int i = 0; i < quote.length(); i++) {

            // Count spaces
            if(quote.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        // Display quote
        System.out.println("\nQuote:");
        System.out.println(quote);

        // Display number of spaces
        System.out.println("Total spaces: " + spaceCount);

        input.close();
    }
}