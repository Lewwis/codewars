package org.onlywar.javastuff;

/* Practice for Functional interfaces */


import java.util.List;
import java.util.function.*;

public abstract class FInterfaces {

    private static boolean testPredicate(int n) {
        Predicate<Integer> p = i -> i < 10;
        return p.test(n);
    }

    private static boolean testBiPredicate(Integer a, List<Integer> b) {
        BiPredicate<Integer, List<Integer>> bp = (i, l) -> l.contains(i);
        return bp.test(a, b);
    }

    private static void testConsumer(int n) {
        Consumer<Integer> c = (i) -> System.out.println("Consuming " + i);
        c.accept(n);
    }

    private static void testBiConsumer(int n, String s) {
        BiConsumer<Integer, String> bc = (i, st) -> System.out.println("Consuming " + n + st);
        bc.accept(n, s);
    }

    private static List<Integer> testFunction(Integer[] n) {
        Function<Integer[], List<Integer>> f = List::of;
        return f.apply(n);
    }

    private static Integer testBiFunction(int a, int b) {
        BiFunction<Integer, Integer, Integer> bf = Integer::sum;
        return bf.apply(a, b);
    }

    private static double testSupplier() {
        Supplier<Double> s = Math::random;
        return s.get();
    }

    public static void play() {
        System.out.println("----------- Functional Interfaces");
        System.out.println("Predicate: " + testPredicate(100));
        System.out.println("BiPredicate: " + testBiPredicate(4, List.of(1, 2, 3, 4, 5)));
        System.out.print("Consumer: ");
        testConsumer(1);
        System.out.print("Bi Consumer: ");
        testBiConsumer(1, " OnlyOneNumberOne");
        System.out.println("Function: " + testFunction(new Integer[]{5, 4, 3 , 2, 1}));
        System.out.println("BiFunction: " + testBiFunction(1, 2));
        System.out.println("Supplier: " + testSupplier());
    }

}
