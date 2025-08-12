package dp;

import java.math.BigInteger;
import java.util.HashMap;

public class fibonacciModified {
    public static void main(String[] args) {
        fibonacciModified(0, 1, 5);
    }

    public static int fibonacciModified(int t1, int t2, int n) {
        HashMap<Integer, BigInteger> map = new HashMap<>();
        return fibonacci(n, BigInteger.valueOf(t1), BigInteger.valueOf(t2), map).intValue();
    }

    public static BigInteger fibonacci(int n, BigInteger t1, BigInteger t2, HashMap<Integer, BigInteger> memo) {
        if (n == 1) return t1;
        if (n == 2) return t2;

        if (memo.containsKey(n)) return memo.get(n);

        BigInteger val = fibonacci(n - 2, t1, t2, memo).add(
                fibonacci(n - 1, t1, t2, memo).pow(2));
        memo.put(n, val);
        return val;
    }

}
