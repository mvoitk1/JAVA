package collections.simulator;

import java.util.*;
import java.util.function.Predicate;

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
        Map<Card.CardValue, Integer> valueCount = countValues();
        Map<Card.CardSuit, Integer> suitCount = countSuits();

        Map<HandType, Predicate<Map<Card.CardValue, Integer>>> handCheckers = Map.of(
                HandType.FOUR_OF_A_KIND, this::isFourOfAKind,
                HandType.FULL_HOUSE, this::isFullHouse,
                HandType.TRIPS, this::isTrips,
                HandType.TWO_PAIRS, this::isTwoPairs,
                HandType.ONE_PAIR, this::isOnePair
        );

        if (isStraightFlush(suitCount)) { return HandType.STRAIGHT_FLUSH; }
        if (isFullHouse(valueCount)) { return HandType.FULL_HOUSE; }
        if (isFlush(suitCount)) { return HandType.FLUSH; }
        if (isStraight()) { return HandType.STRAIGHT; }

        return handCheckers.entrySet().stream()
                .filter(entry -> entry.getValue().test(valueCount))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(HandType.HIGH_CARD);
    }

    private Map<Card.CardValue, Integer> countValues() {
        Map<Card.CardValue, Integer> valueCount = new HashMap<>();
        for (Card card : cards) {
            valueCount.put(card.getValue(), valueCount.getOrDefault(card.getValue(), 0) + 1);
        }
        return valueCount;
    }

    private Map<Card.CardSuit, Integer> countSuits() {
        Map<Card.CardSuit, Integer> suitCount = new HashMap<>();
        for (Card card : cards) {
            suitCount.put(card.getSuit(), suitCount.getOrDefault(card.getSuit(), 0) + 1);
        }
        return suitCount;
    }

    private boolean isFlush(Map<Card.CardSuit, Integer> suitCount) {
        return suitCount.values().stream().anyMatch(count -> count >= 5);
    }

    private boolean isStraight() {
        List<Integer> sortedValues = cards.stream().map(card -> card.getValue().ordinal()).sorted().toList();

        for (int i = 0; i <= sortedValues.size() - 5; i++) {
            if (sortedValues.get(i + 4) - sortedValues.get(i) == 4) {
                return true;
            }
        }

        return new HashSet<>(sortedValues).containsAll(List.of(0, 1, 2, 3, 12));
    }

    private boolean isStraightFlush(Map<Card.CardSuit, Integer> suitCount) {
        return isFlush(suitCount) && isStraight();
    }

    private boolean isFourOfAKind(Map<Card.CardValue, Integer> valueCount) {
        return valueCount.containsValue(4);
    }

    private boolean isFullHouse(Map<Card.CardValue, Integer> valueCount) {
        return valueCount.containsValue(3) && valueCount.containsValue(2);
    }

    private boolean isTrips(Map<Card.CardValue, Integer> valueCount) {
        return valueCount.containsValue(3);
    }

    private boolean isTwoPairs(Map<Card.CardValue, Integer> valueCount) {
        return valueCount.values().stream()
                .filter(count -> count == 2)
                .count() == 2;
    }

    private boolean isOnePair(Map<Card.CardValue, Integer> valueCount) {
        return valueCount.values().stream()
                .filter(count -> count == 2)
                .count() == 1;
    }

    public boolean contains(Card card) {
        return cards.stream().anyMatch(c -> c.getValue().equals(card.getValue()) && c.getSuit().equals(card.getSuit()));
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
