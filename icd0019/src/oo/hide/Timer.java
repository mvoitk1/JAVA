package oo.hide;

public class Timer {
    private final long startTime;

    public Timer() {
        startTime = System.currentTimeMillis();
    }

    public String getPassedTime() {
        long currentTime = System.currentTimeMillis();
        return (currentTime - startTime) / 1000 + "s";
    }
}
