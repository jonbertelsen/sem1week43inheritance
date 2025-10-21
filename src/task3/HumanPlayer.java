package task3;

import java.util.Scanner;

public class HumanPlayer implements IPlayer {
    private Scanner scanner = new Scanner(System.in);
    @Override
    public int guessANumber(int min, int max) {
        System.out.println("Indtast et nummer mellem " + min + " og " + max);
        return scanner.nextInt();
    }
}
