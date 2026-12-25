import java.util.Scanner;

public class program {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int secret = 17;
        int guess;

        System.out.println("Welcome to Number Guessing Game!");

        System.out.print("Guess a number: ");
        guess = sc.nextInt();

        while (guess != secret) {

            if (guess < secret) {
                System.out.println("Too small! Try again.");
            }
            else {
                System.out.println("Too big! Try again.");
            }

            System.out.print("Guess again: ");
            guess = sc.nextInt();
        }

        System.out.println("Congratulations! You guessed it.");

        sc.close();
    }
}
