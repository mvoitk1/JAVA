package ex1t;

public class RotatingList {

    private int[] data;
    private int size = 0;
    private int start = 0;

    public RotatingList(int capacity) {
        data = new int[capacity];
    }

    public String getInternalState() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < data.length; i++) {
            sb.append(data[i]);
            if (i != data.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void add(int element) {
        if (size < data.length) {
            data[size] = element;
            size++;
        }
        else {
            data[start] = element;
            start++;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            int index = (start + i) % data.length;
            sb.append(data[index]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
