package za.makkuu.CardGameFramework;

import za.makkuu.CardGameFramework.Cards.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingDeque;
import java.util.stream.Stream;

public class Deck {

    List<Card> deckTemplate;
    List<Card> workingDeck;

    /**
     * Constructor for standard one shoe deck with optional jokers
     * @param addJokers true if jokers should be added to deck (standard amount of 2)
     */
    public Deck(boolean addJokers) {
        deckTemplate = Collections.synchronizedList(new ArrayList<>());
        addShoe();
        if(addJokers) addJokers(2);


    }

    private void addShoe() {
        for(Suit suit : Suit.values())
        {
            addNumberCards(suit);
            addFaceCards(suit);
        }
    }

    private void addNumberCards(Suit suit) {
        for (int numberCardLoop = 2;
        numberCardLoop<=10; numberCardLoop++)
        {
            deckTemplate.add(new NumberCard(numberCardLoop, suit));
        }
    }

    private void addFaceCards(Suit suit) {
        for (FaceCardValue value : FaceCardValue.values())
        {
            deckTemplate.add(new FaceCard(value, suit));
        }
    }

    private void addJokers(int numberOfJokers)
    {
        for (int jokersAdded = 1; jokersAdded <= numberOfJokers; jokersAdded++) {
            deckTemplate.add(new Joker());
        }
    }

    public Card drawCard()
    {
        Stream<Card> stream = deckTemplate.stream();

        return deckIterator.next();
    }

    private static class DeckIterator<T,C extends Iterable<T>> implements Iterator<T>
    {

        BlockingDeque<T> collection;

        @Override
        public boolean hasNext() {
            return false;
        }

        @Override
        public T next() {
            collection.
            return null;
        }
    }

}


