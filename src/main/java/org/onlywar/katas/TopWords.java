package org.onlywar.katas;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TopWords {

    public static List<String> top3_j21(String s) {

        List<String> r = new ArrayList<>();

        Arrays.stream(s.toLowerCase()
                        .replaceAll("[^a-zA-Z']", " ")
                        .replaceAll("\s+", " ")
                        .trim()
                .split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparingLong(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .toList()
                .reversed()
                .forEach( w -> {
                    if (r.size() < 3 && !w.matches("^'+$")) r.add(w);
                });

        return r;
    }

    public static List<String> top3(String s) {

        List<String> result = new ArrayList<>();

        List<String> r = new ArrayList<>(Arrays.stream(s.toLowerCase()
                        .replaceAll("^(?=.*[a-zA-Z])[a-zA-Z']+$", " ")
                        .replaceAll("\s+", " ")
                        .trim()
                        .split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparingLong(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .toList());

        r.removeIf(w -> w.matches("^'+$"));
        Collections.reverse(r);

        r.forEach(w -> {
            if (result.size() < 3 && !w.isBlank() && !w.equals("'")) result.add(w);
        });

        return result;
    }

    public static void play() {
        System.out.println("Top Words J21: " + top3_j21("  '''''  "));
        System.out.println("Top Words: " + top3("  '''''  "));
    }
}
