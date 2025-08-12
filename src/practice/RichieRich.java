package practice;

public class RichieRich {
    public static String highestValuePalindrome(String s, int n, int k) {
        // Write your code here
        char[] left = null;
        char[] right = null;
        char middle = ' ';
        boolean isOdd = n % 2 != 0;

        if (n % 2 == 0) {
            left = s.substring(0, n / 2).toCharArray();
            right = new StringBuilder(s.substring(n / 2)).reverse().toString().toCharArray();
        } else {
            left = s.substring(0, n / 2).toCharArray();
            right = new StringBuilder(s.substring(n / 2 + 1)).reverse().toString().toCharArray();
            middle = s.charAt(n / 2);
        }
        boolean[] changes = new boolean[left.length];
        for (int i = 0; i < left.length; i++) {
            if (left[i] != right[i]) {
                char maxChar = (char) Math.max(left[i], right[i]);
                left[i] = right[i] = maxChar;
                changes[i] = true;
                k--;

            }
        }
        if (k < 0) {
            return "-1";
        }
        for (int i = 0; i < left.length; i++) {
            if (k > 0) {
                if (left[i] != '9') {
                    if (changes[i]) {
                        left[i] = right[i] = '9';
                        k--;
                    } else if (k > 1) {
                        left[i] = right[i] = '9';
                        k -= 2;
                    }


                }

            } else {
                break;
            }

        }
        if (k > 0) {
            middle = '9';
        }

        StringBuilder result = new StringBuilder();
        result.append(left);
        if (isOdd) {
            result.append(middle);
        }

        for (int i = right.length - 1; i >= 0; i--) {
            result.append(right[i]);
        }
        return result.toString();
    }
}
