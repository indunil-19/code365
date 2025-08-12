package practice;

import java.util.HashMap;

public class RepeatedString {
}

class Result {

    /*
     * Complete the 'repeatedString' function below.
     *
     * The function is expected to return a LONG_INTEGER.
     * The function accepts following parameters:
     *  1. STRING s
     *  2. LONG_INTEGER n
     */

    public static long repeatedString(String s, long n) {
        // Write your code here
        int length = s.length();
        int a_count = 0;
        HashMap<String, Integer> cummulatvie_a_count = new HashMap<>();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            int a_count_in_prevoius_index = 0;
            if (i != 0) {
                a_count_in_prevoius_index += cummulatvie_a_count.get(String.valueOf(i - 1));
            }

            if (c == 'a') {
                a_count += 1;
                a_count_in_prevoius_index += 1;

            }
            cummulatvie_a_count.put(String.valueOf(i), a_count_in_prevoius_index);
        }

        long num_of_repeated_subs = n / length;

        long len_of_rest = n % length;
        if (len_of_rest > 0) {
            return num_of_repeated_subs * a_count + cummulatvie_a_count.get(String.valueOf(len_of_rest - 1));
        } else {
            return num_of_repeated_subs * a_count;
        }


    }

}
