package backtrack;

public class backtrack {
    public static int powerSum(int X, int n) {
        // Find the maximum number i such that i^n <= X
        int maxNum = (int) Math.floor(Math.pow(X, 1.0 / n));
        return backtrack(X, n, 1, 0, maxNum);
    }

    private static int backtrack(int target, int n, int currentNum, int currentSum, int maxNum) {
        // Base cases
        if (currentSum == target) {
            return 1; // Found a valid combination
        }
        if (currentSum > target || currentNum > maxNum) {
            return 0; // Sum overshot or no more numbers to try
        }

        int ways = 0;
        // Try including currentNum^n
        int power = (int) Math.pow(currentNum, n);
        if (currentSum + power <= target) {
            ways += backtrack(target, n, currentNum + 1, currentSum + power, maxNum);
        }
        // Skip currentNum and try the next number
        ways += backtrack(target, n, currentNum + 1, currentSum, maxNum);

        return ways;
    }

    public static void main(String[] args) {
        // Test cases
        System.out.println(powerSum(10, 2));  // Expected: 1 (1^2 + 3^2 = 10)
        System.out.println(powerSum(100, 2)); // Expected: 3 (6^2 + 8^2, 1^2 + 3^2 + 4^2 + 8^2, 10^2)
        System.out.println(powerSum(100, 3)); // Expected: 1 (1^3 + 2^3 + 3^3 + 4^3 = 100)

    }
}
