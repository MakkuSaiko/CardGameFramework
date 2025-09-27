package za.makkuu.CardGameFramework.Cards;

import za.makkuu.CardGameFramework.Exceptions.CardValueOutOfRange;

public class NumberCard {
    private final Suit suit;
    private final int value;
    private String[] faceCardStringLookup;

    /**
     * Constructor for Playing Card
     * @param suit Card suit from Suit Enum
     * @param value Valid values: 2-10, 1 Representing Ace, 11 Representing Jack, 12 Representing Queen and 13 Representing King
     */
    public NumberCard(Suit suit, int value) {
        if(value<2||value>10) throw new CardValueOutOfRange(
                "Card Value is not in valid range. Expected: 2-10, Received:"
                        + value
        );
        this.suit = suit;
        this.value = value;
        initialiseFaceCardStringLookup();
    }

    public Suit getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {

        return String.format(
                "%s of %s",
                faceCardStringLookup[value-1],
                suit.toString()
        );
    }

    private void initialiseFaceCardStringLookup()
    {
        faceCardStringLookup = new String[]{
                "Ace",
                "2",
                "3",
                "4",
                "5",
                "6",
                "7",
                "8",
                "9",
                "10",
                "Jack",
                "Queen",
                "King"
        };
    }

}
