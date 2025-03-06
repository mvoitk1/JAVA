package oo.hide;

public class Fibonacci {
    private int prev = 0;
    private int curr = 1;

    public int nextValue() {
        int oldPrev = prev;
        int next = prev + curr;
        prev = curr;
        curr = next;
        return oldPrev;
    }

}
