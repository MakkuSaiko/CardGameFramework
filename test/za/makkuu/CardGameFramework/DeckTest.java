package za.makkuu.CardGameFramework;

import org.junit.jupiter.api.Test;
import za.makkuu.CardGameFramework.Cards.Card;

class DeckTest {

    @Test
    public void testCardValues()
    {
        for(int loop = 1; loop <=13; loop++)
        {
//            System.out.println(
//                    new Deck.Card(Card.Suit.CLUBS,loop).toString() + "\n" +
//            new Deck.Card(Card.Suit.SPADES,loop).toString() + "\n" +
//            new Deck.Card(Card.Suit.HEARTS,loop).toString() + "\n" +
//            new Deck.Card(Card.Suit.DIAMONDS,loop).toString() + "\n"
//            );
        }
    }

    @Test
    public void testDecKCutting()
    {

        Deck deck = new Deck(true);
        System.out.println(deck.toString());
        deck.cutDeckHalf();
        System.out.println(deck.toString());
    }

}