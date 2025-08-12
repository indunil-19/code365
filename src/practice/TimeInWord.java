package practice;

import java.util.Map;

public class TimeInWord {
    public static String timeInWords(int h, int m) {
        // Write your code here

        Map<String, String> numToWordMap = Map.ofEntries(
                Map.entry("1", "one"),
                Map.entry("2", "two"),
                Map.entry("3", "three"),
                Map.entry("4", "four"),
                Map.entry("5", "five"),
                Map.entry("6", "six"),
                Map.entry("7", "seven"),
                Map.entry("8", "eight"),
                Map.entry("9", "nine"),
                Map.entry("10", "ten"),
                Map.entry("11", "eleven"),
                Map.entry("12", "twelve"),
                Map.entry("13", "thirteen"),
                Map.entry("14", "fourteen"),
                Map.entry("15", "fifteen"),
                Map.entry("16", "sixteen"),
                Map.entry("17", "seventeen"),
                Map.entry("18", "eighteen"),
                Map.entry("19", "nineteen"),
                Map.entry("20", "twenty"),
                Map.entry("21", "twenty one"),
                Map.entry("22", "twenty two"),
                Map.entry("23", "twenty three"),
                Map.entry("24", "twenty four"),
                Map.entry("25", "twenty five"),
                Map.entry("26", "twenty six"),
                Map.entry("27", "twenty seven"),
                Map.entry("28", "twenty eight"),
                Map.entry("29", "twenty nine"),
                Map.entry("30", "thirty")
        );


        if (m == 0) {
            return numToWordMap.get(String.valueOf(h)) + " o' clock";
        } else if (m == 15) {
            return "quarter past " + numToWordMap.get(String.valueOf(h));
        } else if (m == 30) {
            return "half past " + numToWordMap.get(String.valueOf(h));
        } else if (m == 45) {
            return "quarter to " + numToWordMap.get(String.valueOf(h + 1));
        } else if (0 < m && m < 30) {
            return numToWordMap.get(String.valueOf(h)) + " minutes past " + numToWordMap.get(String.valueOf(m));
        }
        return numToWordMap.get(String.valueOf(60 - m)) + " minutes to " + numToWordMap.get(String.valueOf(h + 1));

    }
}
