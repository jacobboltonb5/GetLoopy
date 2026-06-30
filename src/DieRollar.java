import java.util.Random;
import java.util.Scanner;

public class DieRollar {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner input = new Scanner(System.in);
        String again;

        do {
            // Table header
            System.out.printf("%-8s%-8s%-8s%-8s%-8s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("--------------------------------------------");

            int roll = 0;
            int die1, die2, die3;

            // Keep throwing until all three dice match (a triple)
            do {
                roll++;
                die1 = random.nextInt(6) + 1;
                die2 = random.nextInt(6) + 1;
                die3 = random.nextInt(6) + 1;
                int sum = die1 + die2 + die3;
                System.out.printf("%-8d%-8d%-8d%-8d%-8d%n", roll, die1, die2, die3, sum);
            } while (!(die1 == die2 && die2 == die3));

            System.out.println("Triple! It took " + roll + " rolls.");

            // Offer to continue until the user quits
            System.out.print("\nRoll for another triple? (Y/N): ");
            again = input.next();
            System.out.println();

        } while (again.equalsIgnoreCase("Y"));

        System.out.println("Thanks for playing!");
    }
}