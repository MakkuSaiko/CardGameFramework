package za.makkuu.CardGameFramework.Cards.PlayingCards;

import za.makkuu.CardGameFramework.Exceptions.CardValueOutOfRange;

public class NumberCard extends ValuedCard{

    private final int value;

    /**
     * Constructor for Playing Card
     * @param suit Card suit from Suit Enum
     * @param value Valid values: 2-10, 1 Representing Ace, 11 Representing Jack, 12 Representing Queen and 13 Representing King
     */
    public NumberCard(int value, Suit suit) {
        super(suit);
        if(value<2||value>10) throw new CardValueOutOfRange(
                "Card Value is not in valid range. Expected: 2-10, Received:"
                        + value
        );
        this.value = value;
    }


    public int getValue() {
        return value;
    }

    @Override
    public String toString() {

        return String.format(
                "%d of %s",
                value,suit.toString()
        );
    }

//    private void initialiseFaceCardStringLookup()
//    private String[] faceCardStringLookup;
//    {
//        faceCardStringLookup = new String[]{
//                "Ace",
//                "2",
//                "3",
//                "4",
//                "5",
//                "6",
//                "7",
//                "8",
//                "9",
//                "10",
//                "Jack",
//                "Queen",
//                "King"
//        };
//    }

}
