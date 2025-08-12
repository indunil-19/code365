package sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class closestNumbers {
    public static void main(String[] args) {

    }

    public static List<Integer> closestNumbers(List<Integer> arr) {
        List<Integer> result = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        arr.forEach(num -> {
            map.put(num, map.getOrDefault(num, 0) + 1);
        });

        arr.forEach(num -> {
            if (map.get(num + 1) != null) {
                result.addAll(List.of(num, num + 1));
            }
        });
        Collections.sort(result);
        return result;
    }
}
