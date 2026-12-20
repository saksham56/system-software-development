import java.util.Arrays;

public class Stats {
    private int[] values;

    private int count;

    public Stats(int capacity) {
        values = new int[capacity];
    }

    public void addValue(int value) {
        values[count] = value;
        count++;
    }

    public int getCount() {
        return values.length;
    }

    public int getMaximum() {
        int max = values[0];

        for (int i = 1; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
            }
        }
        return max;
    }

    public int getMinimum() {
        int min = values[0];

        for (int i = 1; i < values.length; i++) {
            if (values[i] < min) {
                min = values[i];
            }
        }
        return min;
    }

    public int getTotal() {
        int total = 0;

        for (int i = 0; i < values.length; i++) {
            total += values[i];
        }
        return total;
    }

    public double getAverage() {
        return getTotal() / (double) values.length;
    }

    @Override
    public String toString() {
        return Arrays.toString(values);
    }
}
