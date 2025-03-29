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
        if (isFlush()) {
            return HandType.FLUSH;
        }
        if (isStraight()) {
            return HandType.STRAIGHT;
        }
        if (isTrips()) {
            return HandType.TRIPS;
        }
        if (isTwoPairs()) {
            return HandType.TWO_PAIRS;
        }
        if (isOnePair()) {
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

    private boolean isFlush() {
        return getSuitCounts().values().stream().anyMatch(count -> count >= 5);
    }

    private boolean isStraight() {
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
        return isFlush() && isStraight();
    }

    private boolean isFourOfAKind() {
        return getValueCounts().containsValue(4L);
    }

    private boolean isFullHouse() {
        Map<Card.CardValue, Long> valueCounts = getValueCounts();
        return valueCounts.containsValue(3L) && valueCounts.containsValue(2L);
    }

    private boolean isTrips() {
        return getValueCounts().containsValue(3L);
    }

    private boolean isTwoPairs() {
        return getValueCounts().values().stream()
                .filter(count -> count == 2)
                .count() == 2;
    }

    private boolean isOnePair() {
        return getValueCounts().containsValue(2L);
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
