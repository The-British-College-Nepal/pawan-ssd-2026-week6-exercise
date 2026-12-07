package collections;

import java.util.Stack;

/**
 * A simple number sorter based on the use of two stacks.
 *
 * Your task in Issue #2:
 * Implement sort(int[] numbers, boolean ascending) using two Stack<Integer> instances
 * (srcStack and destStack) and print the sorted numbers prefixed with "Sorted: ".
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class NumberSorter {

    /**
     * Sorts the given array of integers into order, then outputs to the console.
     *
     * @param numbers   the numbers to be sorted and output.
     * @param ascending a flag that indicates whether to sort into ascending (true)
     *                  or descending (false) order.
     */
    public void sort(int[] numbers, boolean ascending) {
        Stack<Integer> srcStack = new Stack<>();
        Stack<Integer> destStack = new Stack<>();

        for (int number : numbers) {
            srcStack.push(number);
        }

        while (!srcStack.isEmpty()) {
            int next = srcStack.pop();
            while (!destStack.isEmpty()
                    && ((ascending && destStack.peek() > next)
                    || (!ascending && destStack.peek() < next))) {
                srcStack.push(destStack.pop());
            }
            destStack.push(next);
        }

        System.out.print("Sorted:");
        for (int number : destStack) {
            System.out.print(" " + number);
        }
        System.out.println();
    }
}
