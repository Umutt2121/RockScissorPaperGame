public class StatMaker {

    public static void processMoves(Gamer g1, Gamer g2) {
        if (g1.sign == null || g2.sign == null || Arena.isGameOver)
            return;
        if (g1.sign == g2.sign) {
            Gamer.numOfDraw++;
        }
        else if ((g1.sign == HandSign.PAPER && g2.sign == HandSign.ROCK) ||
                (g1.sign == HandSign.SCISSOR && g2.sign == HandSign.PAPER) ||
                (g1.sign == HandSign.ROCK && g2.sign == HandSign.SCISSOR)) {
            Gamer.numOfWin++;
        }
        else {
            // Gamer2 wins
        }
        Gamer.numOfTrials++;
    }

    public static void displayScores(Gamer g1, Gamer g2) {
        System.out.println(g1.name + " wins: " + Gamer.numOfWin +
                " Win rate: " +
                (Gamer.numOfTrials == 0 ? 0 :
                        (float) Gamer.numOfWin / Gamer.numOfTrials * 100) + "%");

        System.out.println("Number of draws: " + Gamer.numOfDraw);
        System.out.println("Total games: " + Gamer.numOfTrials);
    }
}