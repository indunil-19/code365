package practice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CodelandUsernameValidation {
    public static String CodelandUsernameValidation(String str) {
        int lenght = str.length();
        if (lenght <= 25 && lenght >= 4) {
            if (Character.isLetter(str.charAt(0))) {
                Pattern pattern = Pattern.compile("^[a-zA-Z0-9_]*$");
                Matcher m = pattern.matcher(str);
                if (m.find()) {
                    if (str.charAt(str.length() - 1) != '_') {
                        return "true";
                    }
                }
            }
        }
        return "false";
    }
}
