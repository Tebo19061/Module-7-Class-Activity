import java.util.Scanner;

public class BabyNameComparison {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Baby Name Comparison Generator");

        System.out.print("Enter first name 1: ");
        String name1 = input.nextLine();

        System.out.print("Enter first name 2: ");
        String name2 = input.nextLine();

        System.out.print("Enter first name 3: ");
        String name3 = input.nextLine();

        // Verify none of the names are empty
        if(name1.isEmpty() || name2.isEmpty() || name3.isEmpty()){
            System.out.println("Error: Names cannot be empty.");
        } else {

            int count = 0;

            System.out.println("\nPossible baby name combinations:\n");

            // Display combinations
            System.out.println(name1 + " " + name2);
            count++;

            System.out.println(name1 + " " + name3);
            count++;

            System.out.println(name2 + " " + name3);
            count++;

            // Print total combinations
            System.out.println("\nTotal combinations: " + count);
        }

        input.close();
    }
}