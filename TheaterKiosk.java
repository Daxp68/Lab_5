// Pseudo code:
// 1. Ask user for their age
// 2. If age >= 21, display message about wristband
// 3. Else, do nothing

import java.util.Scanner;

public class TheaterKiosk {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int age = 0;
        String trash = "";

        System.out.print("Enter your age: ");

        if (in.hasNextInt()) {
            age = in.nextInt();
            in.nextLine();

            if (age >= 21) {
                System.out.println("You get a paper wristband.");
            }
        } else {
            trash = in.nextLine();
            System.out.println("Invalid input: " + trash);
        }
    }
}
