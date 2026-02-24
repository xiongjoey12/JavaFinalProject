import java.util.ArrayList;
import java.util.List;

public class Player {

	// Each player has a hand of cards
    private List<Card> hand = new ArrayList<>();
    
 // Score starts at 0
    private int score;
    private String name;

    // Constructor sets player name and starting score
    public Player(String name) {
        this.name = name;
        this.score = 0;
        
    }

    public void describe() {
        System.out.println(name + "'s hand:");
        for (Card card : hand) {
            card.describe();
            
        }
        
        System.out.println("Score: " + score);
        
    }
    // Removes and returns the top card from the player's hand
    public Card flip() {
        return hand.remove(0);
        
    }
    // Draws a card from the deck and adds it to the player's hand
    public void draw(Deck deck) {
        hand.add(deck.draw());
        
    }
    // Adds 1 point to the player's score
    public void incrementScore() {
        score++;
        
    }

    public int getScore() {
        return score;
        
    }

    public String getName() {
        return name;
        
    }
}
