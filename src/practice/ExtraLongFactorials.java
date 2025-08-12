package practice;

import java.math.BigInteger;

public class ExtraLongFactorials {
    public static void extraLongFactorials(int n) {
        // Write your code here
        BigInteger result = BigInteger.valueOf(n);
        for (int i = n; i > 1; i--) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        System.out.println(result);
    }
}
