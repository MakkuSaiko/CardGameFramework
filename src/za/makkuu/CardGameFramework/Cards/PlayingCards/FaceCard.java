package za.makkuu.CardGameFramework.Cards.PlayingCards;

public class FaceCard extends ValuedCard{

    FaceCardValue value;

    public FaceCard(FaceCardValue value, Suit suit) {
        super(suit);
        this.value = value;
    }

    public FaceCardValue getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.format(
                "%s of %s",
                value.toString(),suit.toString()
        );
    }
}
