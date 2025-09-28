package za.makkuu.CardGameFramework.Cards;

public class ValuedCard extends Card{

    protected final Suit suit;

    public ValuedCard(Suit suit) {
        this.suit = suit;
    }

    public Suit getSuit() {
        return suit;
    }


}
