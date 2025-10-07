import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int randomNumber = rand.nextInt(10) +1;
        int guess = 0;
        boolean gameOver = false;

        do{
            System.out.println("Guess a number between 1 and 10: ");
            if (input.hasNextInt()) {
                guess = input.nextInt();
                input.nextLine();
                if (guess >= 1 && guess <= 10) {
                    gameOver = true;
                } else {
                    System.out.println("Your guess must be between 1 and 10.");
                }
            }else{
                System.out.println("Invalid input. Try again. Enter a number.");
                input.nextLine();
            }
        }while(!gameOver);

        System.out.println("The Number was: " + randomNumber);
        if (guess < randomNumber) {
            System.out.println("Too Low");
        } else if (guess > randomNumber) {
            System.out.println("Too High");
        }else{
            System.out.println("Correct!");
        }
        input.close();
    }
}