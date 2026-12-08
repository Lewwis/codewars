package org.onlywar.javastuff;

import org.onlywar.entities.Dog;
import org.onlywar.enums.DogRaces;
import org.onlywar.factories.DogShelter;
import org.onlywar.interfaces.Animal;
import org.onlywar.interfaces.AnimalShelter;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public abstract class PlayingWithStreams {

    public static List<Integer> filterOddNumbers(List<Integer> l) {
        return l.stream().filter(n -> n % 2 == 0).toList();
    }

    public static List<Integer> mappingStringToInteger(String[] a) {
        return Arrays.stream(a).map(Integer::valueOf).toList();
    }

    public static Map<String, List<Dog>> groupingByRace(List<Dog> l) {
        return l.stream().collect(Collectors.groupingBy(Dog::getRace));
    }

    public static Map<String,Integer> findMinMaxAge(List<Dog> l) {
        return l.stream().collect(Collectors.teeing(Collectors.minBy(Comparator.comparing(Dog::getAge)),
                Collectors.maxBy(Comparator.comparing(Dog::getAge)),
                (d1, d2) -> {
                    HashMap<String, Integer> map = new HashMap<>();
                    map.put("Highest", d1.get().getAge());
                    map.put("Lowest", d2.get().getAge());
                    return map;
                }));
    }

    public static Map<String, Long> countByName(List<Dog> l) {
        return l.stream().collect(Collectors.groupingByConcurrent(Dog::getName, Collectors.counting()));
    }

    public static Map<String, Map<Integer, List<Dog>>> groupAllDogs(List<Dog> l) {
        return l.stream().collect(Collectors.groupingBy(Dog::getRace, Collectors.groupingBy(Dog::getAge)));
    }

    public static void play() {
        System.out.println("----------- Playing With Streams");
        System.out.println("Filter Odd Numbers: " + filterOddNumbers(IntStream.range(1, 10).boxed().toList()));
        System.out.println("Map from String: " + mappingStringToInteger(new String[]{"1", "2", "3"}));

        AnimalShelter<Dog> dogShelter = new DogShelter();
        List<Dog> dogs = dogShelter.adoptManyRandom(10);
        System.out.println("Group dogs by race: " + groupingByRace(dogs));
        System.out.println("Group dogs by concurrency: " + countByName(dogs));
        System.out.println("Find Min & Max age: " + findMinMaxAge(dogs));

        dogs.addAll(dogShelter.adoptManyRandom(90));
        Map<String, Map<Integer, List<Dog>>> groupedDogs = groupAllDogs(dogs);
        System.out.println("Group ALL dogs: " + groupAllDogs(dogs));
        System.out.println("Print Only Pomeranians: " + groupedDogs.get(DogRaces.POMERANIAN.toString()));
    }

}
