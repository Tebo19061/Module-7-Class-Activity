public class CountSpaces {

    public static void main(String[] args) {

        String quote = "Believe you can and you're halfway there.";

        int spaceCount = 0;

        // Loop through each character
        for(int i = 0; i < quote.length(); i++) {

            // Check if character is a space
            if(quote.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        // Print results
        System.out.println("Quote:");
        System.out.println(quote);
        System.out.println("\nNumber of spaces: " + spaceCount);
    }
}