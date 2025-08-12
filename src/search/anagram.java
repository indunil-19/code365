package search;

public class anagram {
    public static void main(String[] args) {
        anagram("hhpddlnnsjfoyxpciioigvjqzfbpllssuj");
    }

    public static int anagram(String s) {
        int size = s.length();
        String left = "";
        String right = "";
        if (size % 2 == 0) {
            left = s.substring(0, (int) size / 2);
            right = s.substring((int) size / 2, size);
        } else {
            left = s.substring(0, (int) size / 2);
            right = s.substring((int) size / 2 + 1, size);
        }

        int changes = 0;

        for (int i = 0; i < left.length(); i++) {
            Character leftChar = left.charAt(i);
            Character rightChar = right.charAt(right.length() - i - 1);
            if (leftChar != rightChar) {
                changes++;
            }
        }
        if (changes == 0) {
            return -1;
        }
        return changes;

    }
}
