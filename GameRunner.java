public class GameRunner {
    public static void main(String[] args) {
        System.out.println("Starting Snakes and Ladders Game...");
        System.out.println("A Java GUI application demonstrating data structures without arrays");
        System.out.println();
        System.out.println("Data Structures Used:");
        System.out.println("- HashMap<Integer, Square> for board representation");
        System.out.println("- LinkedList<Snake> for snakes collection");
        System.out.println("- LinkedList<Ladder> for ladders collection"); 
        System.out.println("- Queue<Player> for turn management");
        System.out.println("- List<Player> for all players");
        System.out.println("- LinkedList<String> for game log");
        System.out.println();
        System.out.println("Opening GUI window...");
        
        // Launch the game
        new SnakesAndLaddersGame().setVisible(true);
    }

    @Override
    public String toString() {
        return "GameRunner []";
    }
}