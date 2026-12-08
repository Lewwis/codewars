package org.onlywar.factories;

import org.onlywar.entities.Dog;
import org.onlywar.enums.DogRaces;
import org.onlywar.enums.Names;
import org.onlywar.interfaces.AnimalShelter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class DogShelter implements AnimalShelter<Dog> {

    private final int MIN_AGE = 1;
    private final int MAX_AGE = 13;

    @Override
    public Dog adoptRandom() {
        // Could add all of this instead of name in return statement, but it gets a bit confusing
        String name = Arrays.stream(Names.values())
                .toList()
                .get((int) (Math.random() * (Names.values().length) - 0)).toString();

        int age = IntStream.range(MIN_AGE, MAX_AGE)
                .boxed()
                .toList()
                .get((int) (Math.random() * (Names.values().length) - 0));

        String race = Arrays.stream(DogRaces.values())
                .toList()
                .get((int) (Math.random() * (DogRaces.values().length) - 0)).toString();

        return new Dog(name, age, race);
    }

    @Override
    public List<Dog> adoptManyRandom(int n) {
        List<Dog> dogs = new ArrayList<>();
        if (n > 0) {
            for(int i = 0; i < n; i++){
                dogs.add(adoptRandom());
            }
        }
        return dogs;
    }
}
