package backtrack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations {
    public static void main(String[] args) {
        permute(Arrays.asList(1, 2, 3, 4));
    }

    public static List<List<Integer>> permute(List<Integer> nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), result, new boolean[nums.size()]);
        return result;
    }

    public static void backtrack(List<Integer> nums, List<Integer> permutation, List<List<Integer>> result, boolean[] visited) {
        if (permutation.size() == nums.size()) {
            result.add(new ArrayList<>(permutation));
            return;
        }

        for (int i = 0; i < nums.size(); i++) {
            if (!visited[i]) {
                visited[i] = true;
                permutation.add(nums.get(i));
                backtrack(nums, permutation, result, visited);
                permutation.remove(permutation.size() - 1);
                visited[i] = false;
            }


        }
    }
}
