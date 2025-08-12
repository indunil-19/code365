package dp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class maxSubarray {
    public static void main(String[] args) {
        maxSubarray(Arrays.asList(2, -1, 2, 3, 4, -5));
    }

    public static List<Integer> maxSubarray(List<Integer> arr) {
        HashMap<Integer, Integer> maxSubarrays = new HashMap<>();
        return resolveArray(arr, maxSubarrays, arr.size() - 1);
    }

    private static List<Integer> resolveArray(List<Integer> arr, HashMap<Integer, Integer> maxSubarrays, int n) {

        if (n < 0) {
            return new ArrayList<>();
        }

        List<Integer> test = resolveArray(arr, maxSubarrays, n - 1);
        if (maxSubarrays.getOrDefault(n - 1, 0) + arr.get(n) > maxSubarrays.getOrDefault(n - 1, 0)) {
            test.add(arr.get(n));
            return test;
        }
        return test;
    }
}
