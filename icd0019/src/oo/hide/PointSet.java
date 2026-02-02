package oo.hide;

import java.util.Arrays;
import java.util.Objects;

public class PointSet {
    private Point[] points;
    private int size;

    public PointSet(int capacity) {
        points = new Point[capacity];
        size = 0;
    }

    public PointSet() {
        this(10);
    }

    public void add(Point point) {
        if (!contains(point)) {
            if (size == points.length) {
                points = Arrays.copyOf(points, points.length * 2);
            }
            points[size] = point;
            size++;
        }
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(points[i]);
        }
        return result.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointSet other)) {
            return false;
        }
        if (this.size != other.size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!other.contains(points[i])) {
                return false;
            }
        }
        return true;
    }

    public int size() {
        return size;
    }

    public boolean contains(Point point) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(point, points[i])) {
                return true;
            }
        }
        return false;
    }

    public PointSet subtract(PointSet other) {
        PointSet result = new PointSet(size);
        for (int i = 0; i < size; i++) {
            if (!other.contains(points[i])) {
                result.add(points[i]);
            }
        }
        return result;
    }

    public PointSet intersect(PointSet other) {
        PointSet result = new PointSet(size);
        for (int i = 0; i < size; i++) {
            if (other.contains(points[i])) {
                result.add(points[i]);
            }
        }
        return result;
    }
    public void remove(Point point) {
        for (int i = 0; i < size; i++) {
            if (points[i].equals(point)) {
                points[i] = points[size - 1];
                size--;
                return;
            }
        }
    }

    @Override
    public int hashCode() {
        return 0; // no need to change this
    }
}
