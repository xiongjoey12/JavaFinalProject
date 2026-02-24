import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

	// List that stores all cards in the deck
    private List<Card> cards = new ArrayList<>();

    // Constructor builds the full deck automatically
    public Deck() {
    	
    	// Arrays to help create every suit and rank
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] names = {"Two", "Three", "Four", "Five", "Six", "Seven",
                          "Eight", "Nine", "Ten", "Jack", "Queen", "King", "Ace"};

        int value = 2;
        
        // Nested loops create all 52 card combinations
        for (String name : names) {
            for (String suit : suits) {
                cards.add(new Card(value, name + " of " + suit));
            }
            value++;
            
        }
    }

 	// Randomizes the order of the deck
    public void shuffle() {
        Collections.shuffle(cards);
        
    }
    // Removes and returns the top card
    public Card draw() {
        return cards.remove(0);
        
    }
}
