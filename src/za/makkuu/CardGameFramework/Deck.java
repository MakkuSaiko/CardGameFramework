package za.makkuu.CardGameFramework;

import za.makkuu.CardGameFramework.Cards.Card;
import za.makkuu.CardGameFramework.Deck.Card;
import java.util.concurrent.LinkedBlockingDeque;

public class Deck extends LinkedBlockingDeque<Card> {





    public Deck() {
        super(52);
        for (int cardValue = 1; cardValue <= 13; cardValue++) {
            add(new Card(Card.Suit.CLUBS,cardValue));
            add(new Card(Card.Suit.SPADES,cardValue));
            add(new Card(Card.Suit.DIAMONDS,cardValue));
            add(new Card(Card.Suit.HEARTS,cardValue));

        }
    }


}
