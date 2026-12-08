package org.onlywar.interfaces;

import java.util.List;

public interface AnimalShelter<T> {
    T adoptRandom();
    List<T> adoptManyRandom(int n);
}
