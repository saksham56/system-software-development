import java.util.Arrays;
import java.util.Stack;

public class NumberSorter {
    public void sort(int[] numbers) {
        sort(numbers, true);
    }

    public void sort(int[] numbers, boolean ascending) {
        Stack<Integer> srcStack = new Stack<Integer>();

        Stack<Integer> destStack = new Stack<Integer>();

        for (int number : numbers) {
            srcStack.push(number);
        }

        while (!srcStack.isEmpty()) {
            int current = srcStack.pop();

            while (!destStack.isEmpty() && outOfOrder(destStack.peek(), current, ascending)) {
                srcStack.push(destStack.pop());
            }
            destStack.push(current);
        }

        for (int i = numbers.length - 1; i >= 0; i--) {
            numbers[i] = destStack.pop();
        }
        System.out.println(Arrays.toString(numbers));
    }

    private boolean outOfOrder(int top, int current, boolean ascending) {
        return ascending ? top > current : top < current;
    }
}
