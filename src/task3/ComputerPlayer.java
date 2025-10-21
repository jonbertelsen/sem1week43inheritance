package task3;

import java.util.Random;

public class ComputerPlayer implements IPlayer {
    private Random rnd = new Random();
    @Override
    public int guessANumber(int min, int max) {
        return min + rnd.nextInt(max - min + 1);
    }
}
