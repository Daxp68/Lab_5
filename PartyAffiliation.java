// Pseudo code:
// 1. Ask user to enter first letter of their political affiliation (D, R, I)
// 2. If D → Democratic Donkey
// 3. Else if R → Republican Elephant
// 4. Else if I → Independent Person
// 5. Else → Other

import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String affiliation = "";

        System.out.print("Enter your party affiliation (D, R, I): ");
        affiliation = in.nextLine().toUpperCase();

        if (affiliation.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        } else if (affiliation.equals("R")) {
            System.out.println("You get a Republican Elephant.");
        } else if (affiliation.equals("I")) {
            System.out.println("You get an Independent Person.");
        } else {
            System.out.println("You get an Other.");
        }
    }
}
