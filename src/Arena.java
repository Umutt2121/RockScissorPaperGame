public class Arena {
    public Gamer gamer1;
    public Gamer gamer2;
    static boolean isGameOver = false;

    public void addGamers(Gamer g1, Gamer g2) {
        this.gamer1 = g1;
        this.gamer2 = g2;
    }

    public void startGame() {

        while (!isGameOver) {
            gamer1.move();
            gamer2.move();
            StatMaker.processMoves(gamer1, gamer2);
            StatMaker.displayScores(gamer1, gamer2);
        }
    }
}