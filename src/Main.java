import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        int birthMonth = 0;
        String trash = "";
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your birth month (1-12): ");
        if (in.hasNextInt()) {
            birthMonth = in.nextInt();
            in.nextLine(); // Consume newLine left-over

            if (birthMonth >= 1 && birthMonth <= 12)
            {
                System.out.println("Your birth month is " + birthMonth);
            } else
            {
                trash = in.nextLine(); // Read the invalid input
                System.out.println("Your birth month is invalid " + birthMonth);
                System.out.println("Exiting... Run the program again and enter a valid month (1-12). ");
                System.exit(0);

            }


        } else {
            trash = in.nextLine(); // Read the invalid input
            System.out.println("Your birth month is invalid " + birthMonth);
            System.out.println("Exiting... Run the program again and enter a valid month (1-12). ");
            System.exit(0);
        }
    }
}