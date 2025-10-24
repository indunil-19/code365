package leetCode.longestPalindrome;

import java.util.*;

public class BalancedBrackets {

    public static void main(String[] args) {
        String input = "({[]})()[]{)}";

        char[] chars = input.toCharArray();



        List<Character> closingBrackets = Arrays.asList( ')', ']', '}');

        Map<Character, Character> closeToOpeningBracketsMap = new HashMap<>();
        closeToOpeningBracketsMap.put(')', '(');
        closeToOpeningBracketsMap.put(']', '[');
        closeToOpeningBracketsMap.put('}', '{');

        boolean result = true;


        Stack<Character> stack = new Stack<>();
        for(char c : chars)
        {
            if( closingBrackets.contains(c))
            {
                char top = stack.pop();
                if(!closeToOpeningBracketsMap.get(c).equals(top))
                {
                    result  = false;
                    break;
                }

            }
            else
            {
                stack.push(c);
            }
        }
        System.out.println(result);
    }
}
