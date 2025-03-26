package collections.simulator;

import java.util.*;

public class Hand implements Iterable<Card>, Comparable<Hand> {

    private List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    @Override
    public String toString() {
        return cards.toString();
    }
    public HandType getHandType() {
        Map<Card.CardValue, Integer> valueCount = new HashMap<>();
        Map<Card.CardSuit, Integer> suitCount = new HashMap<>();

        for (Card card : cards) {
            valueCount.put(card.getValue(), valueCount.getOrDefault(card.getValue(), 0) + 1);
            suitCount.put(card.getSuit(), suitCount.getOrDefault(card.getSuit(), 0) + 1);
        }

        boolean flush = false;
        for (int count : suitCount.values()) {
            if (count >= 5) {
                flush = true;
                break;
            }
        }

        List<Integer> sortedValues = new ArrayList<>();
        for (Card card : cards) {
            sortedValues.add(card.getValue().ordinal());
        }
        Collections.sort(sortedValues);

        boolean straight = false;
        for (int i = 0; i <= sortedValues.size() - 5; i++) {
            if (sortedValues.get(i + 4) - sortedValues.get(i) == 4) {
                straight = true;
                break;
            }
        }

        if (sortedValues.containsAll(List.of(0, 1, 2, 3, 12))) {
            straight = true;
        }

        if (flush && straight) return HandType.STRAIGHT_FLUSH;
        if (valueCount.containsValue(4)) return HandType.FOUR_OF_A_KIND;
        if (valueCount.containsValue(3) && valueCount.containsValue(2)) return HandType.FULL_HOUSE;
        if (flush) return HandType.FLUSH;
        if (straight) return HandType.STRAIGHT;
        if (valueCount.containsValue(3)) return HandType.TRIPS;

        int pairCount = 0;
        for (int count : valueCount.values()) {
            if (count == 2) {
                pairCount++;
            }
        }

        if (pairCount == 2) return HandType.TWO_PAIRS;
        if (pairCount == 1) return HandType.ONE_PAIR;

        return HandType.HIGH_CARD;
    }

    public boolean contains(Card card) {
        return cards.contains(card);
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    @Override
    public Iterator<Card> iterator() {
        return cards.iterator();
    }

    @Override
    public int compareTo(Hand other) {
        return this.getHandType().compareTo(other.getHandType());
    }

}
