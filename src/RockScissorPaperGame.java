public class RockScissorPaperGame {
    public static void main(String[] args){
        Gamer g1 = new Gamer("Gamer 1");
        Gamer g2 = new Gamer("Gamer 2");

        Arena arena = new Arena();
        arena.addGamers(g1, g2);
        arena.startGame();

    }
}