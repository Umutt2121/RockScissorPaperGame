import java.util.Scanner;
public class Gamer {
    public String name;
    public HandSign sign;
    public static int numOfWin = 0;
    public static int numOfDraw = 0;
    public static int numOfTrials = 0;

    public Gamer(String name) {
        this.name = name;
    }

    public void move() {
        boolean isInputValid = false;
        Scanner input = new Scanner(System.in);
        System.out.println(this.name + " please enter p:paper r:rock s:scissor q:quit");
        do {
            char inChar = input.next().toLowerCase().charAt(0);
            switch (inChar) {

                case 'q':
                    Arena.isGameOver = true;
                    isInputValid = true;
                    break;

                case 'p':
                    sign = HandSign.PAPER;
                    isInputValid = true;
                    break;

                case 'r':
                    sign = HandSign.ROCK;
                    isInputValid = true;
                    break;

                case 's':
                    sign = HandSign.SCISSOR;
                    isInputValid = true;
                    break;

                default:
                    System.out.println("Your input is invalid. Please try again.");
            }

        } while (!isInputValid);
    }
}