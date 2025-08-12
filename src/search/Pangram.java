package search;

import java.util.HashMap;

public class Pangram {
    public static String pangrams(String s) {
        HashMap<Character, Boolean> map = new HashMap<>();
        int count = 0;
        for (Character c : s.toLowerCase().toCharArray()) {
            if (map.get(c) == null && c.charValue() >= 97 && c.charValue() <= 122) {
                count++;
                map.put(c, true);
            }
        }
        if (count == 26) {
            return "Pangram";
        }
        return "Not Pangram";

    }

    public static void main(String[] args) {
        Character c = 'a';
        Character c2 = 'z';
        c.charValue();
        c2.charValue();
        Pangram.pangrams("We promptly judged antique ivory buckles for the next prize");
    }


}
