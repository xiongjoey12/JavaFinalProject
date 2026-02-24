public class Card {
	
	// value is 2–14 (where 11–14 represent Jack, Queen, King, Ace)
    private int value;  
    private String name; 

	// Constructor sets the card value and name when created
    public Card(int value, String name) {
        this.value = value;
        this.name = name;
        
    }

    // Getter returns the numeric value of the card
    public int getValue() {
        return value;
        
    }

    public void setValue(int value) {
        this.value = value;
        
    }
    // Getter returns the name of the card
    public String getName() {
        return name;
        
    }

    public void setName(String name) {
        this.name = name;
        
    }
    // This method prints the card information
    public void describe() {
        System.out.println(name + " (value: " + value + ")");
        
    }
}
