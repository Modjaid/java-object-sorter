package main.model.sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class MergeSort {
    private MergeSort() {
    }

    public static <T> void sort(List<T> items, Comparator<? super T> comparator) {
        List<T> buffer = new ArrayList<>(items);
        sortRange(items, buffer, comparator, 0, items.size());
    }

    private static <T> void sortRange(
            List<T> items, List<T> buffer, Comparator<? super T> comparator,
            int from, int to) {
        if (to - from < 2) {
            return;
        }

        int middle = from + (to - from) / 2;
        sortRange(items, buffer, comparator, from, middle);
        sortRange(items, buffer, comparator, middle, to);

        int left = from;
        int right = middle;

        for (int index = from; index < to; index++) {
            if (left < middle && (right == to
                    || comparator.compare(items.get(left), items.get(right)) <= 0)) {
                buffer.set(index, items.get(left));
                left++;
            } else {
                buffer.set(index, items.get(right));
                right++;
            }
        }

        for (int index = from; index < to; index++) {
            items.set(index, buffer.get(index));
        }
    }
}
