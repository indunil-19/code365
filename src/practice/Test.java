package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
//        String a = "djsdsjdsjdsd";
//        char[] ca = a.toCharArray();
//        for (char c : ca) {
////            System.out.println(c);
//            int j = (int) c;
////            System.out.println(j);
////            System.out.println((char)( j + 1));
//        }
//       String S = new String(ca);
//        System.out.println(S);
//        ArrayList<String> result = new ArrayList<>();
//        result.add(S);
//        result.add("ds");
//        String.join(" ", result);
//        System.out.println(1% 2);

        List<List<String>> list = List.of(Arrays.asList("sqasa", "sdsds", "ade", "ewee"));
        list.stream().forEach(System.out::println);
        list.stream().flatMap(Collection::stream).forEach(System.out::println);
    }
}
