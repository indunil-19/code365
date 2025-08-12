package search;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class Result1 {

    /*
     * Complete the 'shortPalindrome' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts STRING s as parameter.
     */

    public static int shortPalindrome(String s) {
        int count = 0;
        List<String> palindromes = new ArrayList<>();
        for (int i = 0; i < s.length() - 1; i++) {
            for (int j = i + 1; j < s.length(); j++) {
                String substring = s.substring(i, j + 1);
                int len = substring.length();
                if (substring.length() % 2 == 0) {

                    String leftSubstring = substring.substring(0, len / 2);
                    String rightSubstring = substring.substring(len / 2, len);
                    if (leftSubstring.equals(rightSubstring)) {
                        palindromes.add(substring);
                        count++;
                    } else {
                        break;
                    }
                } else {
                    String leftSubstring = substring.substring(0, len / 2);
                    String rightSubstring = substring.substring((len / 2) + 1, len);
                    if (leftSubstring.equals(rightSubstring)) {
                        palindromes.add(substring);
                        count++;
                    } else {
                        break;
                    }
                }
            }
        }
        return count;

    }

}

public class Solution1 {
    public static void main(String[] args) throws IOException {
        Result1.shortPalindrome("aaaaz");
    }
}
