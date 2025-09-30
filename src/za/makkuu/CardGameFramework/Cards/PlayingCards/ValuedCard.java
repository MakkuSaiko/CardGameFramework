package za.makkuu.CardGameFramework.Cards.PlayingCards;

import za.makkuu.CardGameFramework.Cards.Card;

public class ValuedCard extends Card {

    protected final Suit suit;

    public ValuedCard(Suit suit) {
        this.suit = suit;
    }

    public Suit getSuit() {
        return suit;
    }


}
