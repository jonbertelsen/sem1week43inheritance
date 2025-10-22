package guess;

import java.util.ArrayList;
import java.util.Random;

public class SmartMain {
    public static void main(String[] args) {
        Random rnd = new Random();
        int guess;
        int min = 1, max = 10;
        boolean stop = false;
        HumanPlayer otto = new HumanPlayer("Otto");
        HumanPlayer pia = new HumanPlayer("Pia");
        ComputerPlayer robotto = new ComputerPlayer("Robotto");
        ComputerPlayer robine = new ComputerPlayer("Robine");
        ArrayList<Player> players = new ArrayList<>();

        players.add(otto);
        players.add(robotto);
        players.add(pia);
        players.add(robine);

        int numberToGuess = rnd.nextInt(min, max + 1);

        while (!stop) {
            for (Player player : players){
                guess = player.guessANumber(min, max);
                System.out.println(player.getName() + " har gættet på: " + guess);
                if (equal(numberToGuess, guess)){
                    System.out.println(player.getName() + " har vundet");
                    stop = true;
                    break;
                }
            }
        }
    }

    private static boolean equal(int a, int b){
        return a == b;
    }
}
