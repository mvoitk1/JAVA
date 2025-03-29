package collections.simulator;

import java.util.*;
import java.util.stream.Collectors;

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
        if (isStraightFlush()) {
            return HandType.STRAIGHT_FLUSH;
        }
        if (isFourOfAKind()) {
            return HandType.FOUR_OF_A_KIND;
        }
        if (isFullHouse()) {
            return HandType.FULL_HOUSE;
        }
        if (isFlushOnly()) {
            return HandType.FLUSH;
        }
        if (isStraightOnly()) {
            return HandType.STRAIGHT;
        }
        if (isTripsOnly()) {
            return HandType.TRIPS;
        }
        if (isTwoPairsOnly()) {
            return HandType.TWO_PAIRS;
        }
        if (isOnePairOnly()) {
            return HandType.ONE_PAIR;
        }
        return HandType.HIGH_CARD;
    }

    private Map<Card.CardValue, Long> getValueCounts() {
        return cards.stream()
                .collect(Collectors.groupingBy(Card::getValue, Collectors.counting()));
    }

    private Map<Card.CardSuit, Long> getSuitCounts() {
        return cards.stream()
                .collect(Collectors.groupingBy(Card::getSuit, Collectors.counting()));
    }

    private boolean isFlushOnly() {
        return getSuitCounts().values().stream().anyMatch(count -> count >= 5);
    }

    private boolean isStraightOnly() {
        List<Integer> sortedValues = cards.stream()
                .map(card -> card.getValue().ordinal())
                .sorted()
                .distinct()
                .toList();

        for (int i = 0; i <= sortedValues.size() - 5; i++) {
            if (sortedValues.get(i + 4) - sortedValues.get(i) == 4) {
                return true;
            }
        }

        return new HashSet<>(sortedValues).containsAll(List.of(0, 1, 2, 3, 12));
    }

    private boolean isStraightFlush() {
        return isFlushOnly() && isStraightOnly();
    }

    private boolean isFourOfAKind() {
        return getValueCounts().containsValue(4L);
    }

    private boolean isFullHouse() {
        Map<Card.CardValue, Long> valueCounts = getValueCounts();
        return valueCounts.containsValue(3L) && valueCounts.containsValue(2L);
    }

    private boolean isTripsOnly() {
        Map<Card.CardValue, Long> valueCounts = getValueCounts();
        return valueCounts.containsValue(3L) && !valueCounts.containsValue(2L);
    }

    private boolean isTwoPairsOnly() {
        return getValueCounts().values().stream()
                .filter(count -> count == 2)
                .count() == 2;
    }

    private boolean isOnePairOnly() {
        Map<Card.CardValue, Long> valueCounts = getValueCounts();
        return valueCounts.containsValue(2L)
                && valueCounts.values().stream().filter(v -> v == 2L).count() == 1;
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
