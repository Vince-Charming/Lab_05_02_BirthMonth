import java.util.Scanner;

public class BirthMonth {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int birthMonth = 0;
        String trash = "";


        System.out.print("Enter your birth month (1-12): ");


        if (in.hasNextInt()) {
            birthMonth = in.nextInt();
            in.nextLine(); // clear buffer


            if (birthMonth >= 1 && birthMonth <= 12) {
                // The program echoes the input
                System.out.println("Your birth month is: " + birthMonth);
            }

            else {
                // It outputs an error msg
                System.out.println("You entered an incorrect month value: " + birthMonth);
            }
        } else {

            trash = in.nextLine();
            System.out.println("Invalid input: " + trash);
            System.out.println("Run the program again and enter a valid integer!");
        }
    }
}