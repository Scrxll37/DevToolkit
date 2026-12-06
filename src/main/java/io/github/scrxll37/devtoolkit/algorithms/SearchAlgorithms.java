package io.github.scrxll37.devtoolkit.algorithms;

import java.util.Objects;

/**
 * Search and sorting algorithms for integer arrays.
 */
public final class SearchAlgorithms {
    private SearchAlgorithms() {
    }

    /**
     * Finds the first occurrence of a value in an array sorted in ascending order.
     *
     * @param sortedValues array to search; must be sorted in ascending order
     * @param target value to find
     * @return the index of the first matching value, or {@code -1} when absent
     * @throws NullPointerException if {@code sortedValues} is {@code null}
     */
    public static int binarySearch(int[] sortedValues, int target) {
        Objects.requireNonNull(sortedValues, "sortedValues must not be null");
        int low = 0;
        int high = sortedValues.length - 1;
        int result = -1;

        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (sortedValues[middle] < target) {
                low = middle + 1;
            } else {
                if (sortedValues[middle] == target) {
                    result = middle;
                }
                high = middle - 1;
            }
        }
        return result;
    }

    /**
     * Finds the first occurrence of a value in an array.
     *
     * @param values array to search
     * @param target value to find
     * @return the index of the first matching value, or {@code -1} when absent
     * @throws NullPointerException if {@code values} is {@code null}
     */
    public static int linearSearch(int[] values, int target) {
        Objects.requireNonNull(values, "values must not be null");
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Sorts an integer array in ascending order using merge sort.
     *
     * <p>The input array is not modified; the sorted values are returned in a new array.</p>
     *
     * @param values array to sort
     * @return a new array containing the values in ascending order
     * @throws NullPointerException if {@code values} is {@code null}
     */
    public static int[] mergeSort(int[] values) {
        Objects.requireNonNull(values, "values must not be null");
        int[] sorted = values.clone();
        int[] buffer = new int[values.length];
        mergeSort(sorted, buffer, 0, sorted.length);
        return sorted;
    }

    private static void mergeSort(int[] values, int[] buffer, int start, int end) {
        if (end - start < 2) {
            return;
        }
        int middle = start + (end - start) / 2;
        mergeSort(values, buffer, start, middle);
        mergeSort(values, buffer, middle, end);

        int left = start;
        int right = middle;
        int destination = start;
        while (left < middle && right < end) {
            buffer[destination++] = values[left] <= values[right]
                    ? values[left++] : values[right++];
        }
        while (left < middle) {
            buffer[destination++] = values[left++];
        }
        while (right < end) {
            buffer[destination++] = values[right++];
        }
        System.arraycopy(buffer, start, values, start, end - start);
    }
}
