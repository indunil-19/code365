package search;

import java.util.*;

public class MissingNumbers {
    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
        Collections.sort(arr);

        HashMap<Integer, Integer> firstMap = new HashMap<>();
        for (Integer i : arr) {
            firstMap.put(i, firstMap.getOrDefault(i, 0) + 1);

        }
        HashMap<Integer, Integer> secMap = new HashMap<>();
        for (Integer i : brr) {
            secMap.put(i, secMap.getOrDefault(i, 0) + 1);

        }
        int count = 0;
        List<Integer> missing = new ArrayList<>();
        for (Integer i : secMap.keySet()) {
            int gap = secMap.get(i) - firstMap.getOrDefault(i, 0);
            if (gap > 0) {
                missing.add(i);
            }

        }
        return missing;
    }

    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(new Integer[]{203, 204, 205, 206, 207, 208, 203, 204, 205, 206
        });
        List<Integer> brr = Arrays.asList(new Integer[]{203, 204, 204, 205, 206, 207, 205, 208, 203, 206, 205, 206, 204
        });
        missingNumbers(arr, brr);
    }
}
