public class App {

    public static void main(String[] args) {

        Deck deck = new Deck();
        deck.shuffle();

        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");

        for (int i = 0; i < 52; i++) {
            if (i % 2 == 0) {
                player1.draw(deck);
            } else {
                player2.draw(deck);
            }
        }

        for (int i = 0; i < 26; i++) {

            System.out.println("\nRound " + (i + 1));

            Card card1 = player1.flip();
            Card card2 = player2.flip();

            card1.describe();
            card2.describe();

            if (card1.getValue() > card2.getValue()) {
                player1.incrementScore();
                System.out.println(player1.getName() + " wins the round");
            } else if (card2.getValue() > card1.getValue()) {
                player2.incrementScore();
                System.out.println(player2.getName() + " wins the round");
            } else {
                System.out.println("Tie — no point awarded");
                
            }

            System.out.println("Score -> " +
                    player1.getName() + ": " + player1.getScore() +
                    " | " +
                    player2.getName() + ": " + player2.getScore());
            
        }

        System.out.println("\n=== FINAL RESULTS ===");
        System.out.println(player1.getName() + ": " + player1.getScore());
        System.out.println(player2.getName() + ": " + player2.getScore());

        if (player1.getScore() > player2.getScore()) {
            System.out.println("Winner: " + player1.getName());
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("Winner: " + player2.getName());
        } else {
            System.out.println("Game ended in a draw");
        }
    }
}
