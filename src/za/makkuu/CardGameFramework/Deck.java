package za.makkuu.CardGameFramework;

import za.makkuu.CardGameFramework.Cards.*;
import za.makkuu.CardGameFramework.Cards.PlayingCards.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 *
 */
public class Deck {

    List<Card> deck;
    List<Card> removedCards;

    /**
     * Interface for writing custom deck actions applied directly to data structures
     */
    @FunctionalInterface
    public interface CustomDeckAction{
        /**
         * @param deck deck of cards set up by constructor
         * @param removedCards list containing cards removed from deck (e.g. dealt to players)
         */
        void applyAction(List<Card> deck, List<Card> removedCards);
    }


    /**
     * Constructor for creating a deck with custom cards
     * @param cards Collection containing each card to be added to deck
     */
    public Deck(List<Card> cards) {
        deck = Collections.synchronizedList(cards);
        removedCards = Collections.synchronizedList(new ArrayList<>());
    }

    /**
     * Constructor for standard 52 card deck with optional jokers
     * @param addJokers true if 2 jokes should be added to deck
     */
    public Deck(boolean addJokers) {
        deck = Collections.synchronizedList(new ArrayList<>());
        removedCards = Collections.synchronizedList(new ArrayList<>());
        addShoe();
        if(addJokers) addJokers(2);
    }

    //Setup methods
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
            deck.add(new NumberCard(numberCardLoop, suit));
        }
    }

    private void addFaceCards(Suit suit) {
        for (FaceCardValue value : FaceCardValue.values())
        {
            deck.add(new FaceCard(value, suit));
        }
    }

    private void addJokers(int numberOfJokers)
    {
        for (int jokersAdded = 1; jokersAdded <= numberOfJokers; jokersAdded++) {
            deck.add(new Joker());
        }
    }

//=========================================================================================


//Methods for user actions
    public Card drawCardFromFront()
    {
        Card output = deck.removeFirst();
        removedCards.add(output);
        return output;
    }

    public Card drawCardFromBack()
    {
        Card output = deck.removeLast();
        removedCards.add(output);
        return output;
    }

    public Card[] peekDeckAtFront(int quantityToPeek) {
        return peekDeckAtIndex(
                0,
                quantityToPeek,
                false
        );
    }

    public Card[] peekDeckAtBack(int quantityToPeek)
    {
        return peekDeckAtIndex(
                deck.size()-quantityToPeek,
                deck.size(),
                true
        );
    }

    /**
     * Returns a subset containing the requested index
     * @param startIndex Inclusive starting index of subset
     * @param endIndex Exclusive ending index of subset
     * @param descending True if subset must be reversed (Use case for peeking bottom of deck)
     * @return Array containing Cards in selected range
     */
    public Card[] peekDeckAtIndex(int startIndex, int endIndex, boolean descending)
    {List<Card> peekingDeck;
        try{
            peekingDeck = deck.subList(startIndex,endIndex);
        } catch (IndexOutOfBoundsException e) {
            peekingDeck = deck.subList(0,deck.size()-1);
        }
        if(descending) {
            peekingDeck = peekingDeck.reversed();
        }
        return (Card[])peekingDeck.toArray();
    }

    public void cutDeck(int deckCutIndex)
    {
        List<Card> firstHalf = deck.subList(0,deckCutIndex).stream().toList();
        deck.removeAll(firstHalf);
        firstHalf.forEach(card -> deck.addLast(card));
    }

    public void cutDeckHalf()
    {
        int cutIndex = deck.size()/2;
        cutDeck(cutIndex);
    }

    public void cutRandom()
    {
        Random rand  = new Random();
        int firstQuartile = deck.size()/4;
        int thirdQuartile = firstQuartile*3;
        int cutIndex = rand.nextInt(firstQuartile,thirdQuartile);
        cutDeck(cutIndex);
    }

    public void resetDeck()
    {
        deck.addAll(removedCards);
        removedCards.clear();
        shuffleDeck(3);
    }

    public void shuffleDeck(int shufflePasses)
    {
        if(shufflePasses == 0) return;
        cutRandom();
        Collections.shuffle(deck);
        shuffleDeck(shufflePasses-1);
    }

    public void reverse()
    {
        deck = deck.reversed();
    }


    public void applyCustomAction(CustomDeckAction action)
    {
        action.applyAction(deck,removedCards);
    }

    @Override
    public String toString() {
        StringBuilder stringOutput = new StringBuilder();
        deck.forEach(card -> stringOutput.append(card.toString()+"\n"));
        return stringOutput.toString();
    }
}


