package task3;

import java.util.Random;

public class Main {


    public static void main(String[] args) {
        int min = 1, max = 10;

        HumanPlayer otto = new HumanPlayer();
        ComputerPlayer robotto = new ComputerPlayer();
        Random rnd = new Random();

        int numberToGuess = rnd.nextInt(10);
        int guess = -1;
        boolean guessed = false;

        while (!guessed) {
            System.out.println("Human: ");
            guess = otto.guessANumber(min, max);
            guessed = guessed(guess, numberToGuess, "Human");
            System.out.println("Human guess: " + guess);


            if (!guessed) {
                System.out.println("Bot: ");
                guess = robotto.guessANumber(min, max);
                System.out.println("Bot guess: " + guess);
                guessed = guessed(guess, numberToGuess, "Bot");
            }
        }
    }

    private static boolean guessed(int guess, int numberToGuess, String guesser) {
        if (guess == numberToGuess) {
            System.out.println(guesser + " won!!");
            return true;
        }
        ;
        return false;
    }

    ;
}
