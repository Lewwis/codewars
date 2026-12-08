package org.onlywar.katas;

/*
Complete the solution so that it strips all text that follows any of a set of comment markers passed in.
Any whitespace at the end of the line should also be stripped out.
 */
import java.util.Arrays;

public class StripComments {

    public static String stripComments(String text, String[] commentSymbols) {
        if(text.isEmpty()) return text;

        String regex = Arrays.stream(commentSymbols)
                .reduce("[", (s1, s2) -> s1+s2) + "]";

        return text.lines()
                .toList()
                .stream()
                .map(s -> Arrays.stream(s.split(regex)).findFirst().orElse(""))
                .reduce("", (s1, s2) -> s1.replaceAll("\\s+$", "") + "\n" + s2.replaceAll("\\s+$", ""))
                .substring(1);
    }

    public static void play() {
        System.out.println("Strip comments: " + stripComments("apples, pears # and bananas\ngrapes\nbananas !apples", new String[]{"#", "!"}));
    }
}
