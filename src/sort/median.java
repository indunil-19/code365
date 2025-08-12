package sort;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class median {
    public static void main(String[] args) {
        findMedian(Arrays.asList(0, 1, 2, 4, 6, 5, 3));
    }

    public static int findMedian(List<Integer> arr) {
        // Write your code here
        Collections.sort(arr);
        return arr.get((int) (arr.size() / 2));
    }
}
