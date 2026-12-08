package org.onlywar.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.onlywar.interfaces.Animal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Dog implements Animal {

    private String name = "Fido";
    private int age = 1;
    private String race = "Labrador";

    @Override
    public void doSound() {
        System.out.println(name + " is barking");
    }

    @Override
    public String toString() {
        return name + " the Dog, " + age + " years old. I'm a " + race;
    }
}
