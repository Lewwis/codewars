# codewars

Personal Java practice repository. It contains solutions to Codewars katas and small exercises on Streams, collections, functional interfaces and concurrency. This is not a library or an application; it is a place to practice and keep the solutions.

## Technologies

- Java 25 (the project is configured for `temurin-25`; `Main` uses the `static void main()` form without arguments)
- Gradle 9.2.0 via the Gradle Wrapper, Kotlin DSL (`build.gradle.kts`)
- Lombok 1.18.48 (`@Getter`, `@Setter`, `@AllArgsConstructor`, `@NoArgsConstructor`, `@SneakyThrows`)
- JUnit 5 is declared as a test dependency, but the repo has no tests yet

## Project structure

```
src/main/java/org/onlywar/
├── Main.java        Entry point. Uncomment the exercise group you want to run.
├── katas/           Codewars kata solutions
├── javastuff/       Exercises on Streams, functional interfaces and concurrency
├── entities/        Domain classes used by the exercises (Dog)
├── enums/           Enums used to generate sample data (DogRaces, Names)
├── interfaces/      Interfaces (Animal, AnimalShelter<T>)
└── factories/       DogShelter (random Dog generator) and ThreadFactoryExample
```

### `katas/`

| File | Kata |
|------|------|
| `KataSortArray.java` | Sort odd numbers, keep even numbers in place |
| `Greed.java` | Score a Greed dice throw |
| `ProdFib.java` | Find consecutive Fibonacci numbers for a given product |
| `CountIPAddresses.java` | Count IPv4 addresses between two addresses |
| `KataLastDigit.java` | Last digit of a large `a^b` (`BigInteger`) |
| `SecureTester.java` | Validate an alphanumeric string |
| `RomanNumerals.java` | Convert to and from Roman numerals |
| `StripComments.java` | Strip text after comment markers |
| `Snail.java` | Traverse a 2D array in snail order |
| `TopWords.java` | Top 3 most frequent words in a text |
| `MyKatas.java` | Runs all of the katas above |

### `javastuff/`

| File | Topic |
|------|-------|
| `PlayingWithStreams.java` | `filter`, `map`, `groupingBy`, `groupingByConcurrent`, `counting`, `teeing` over a list of `Dog` |
| `FInterfaces.java` | `Predicate`, `BiPredicate`, `Consumer`, `BiConsumer`, `Function`, `BiFunction`, `Supplier` |
| `ConcurrencySeries.java` | `Executor`, `ExecutorService`, `Future`, `CyclicBarrier`, `volatile`, `AtomicInteger`, `synchronized`, `ReentrantLock` |
| `Invoker.java`, `Task.java`, `ReentrantLockTest.java` | Helper classes for the concurrency exercises |

## Build and run

Requirements: JDK 25. Gradle does not need to be installed; the wrapper downloads it.

1. Open `src/main/java/org/onlywar/Main.java` and uncomment the group you want to run:

   ```java
   MyKatas.play();            // all katas
   FInterfaces.play();        // functional interfaces
   PlayingWithStreams.play(); // streams
   ConcurrencySeries.play();  // concurrency
   ```

   To run a single kata, call its `play()` method from `Main`, for example `RomanNumerals.play();`.

2. Compile:

   ```bash
   # Linux / macOS / Git Bash
   ./gradlew build

   # Windows (cmd / PowerShell)
   gradlew.bat build
   ```

3. Run:

   ```bash
   java -cp build/classes/java/main org.onlywar.Main
   ```

Lombok is only needed at compile time, so no extra classpath entries are required to run.

## What I am practicing

- **Streams**: filtering, mapping, reducing and collecting (`groupingBy`, `counting`, `teeing`), primitive streams (`IntStream`).
- **Collections**: `List`, `Map`, nested maps, sequenced collections (`reversed()`), sorting with `Comparator`.
- **Java language structures**: interfaces and generics, enums with fields, functional interfaces, method references, regular expressions, `BigInteger`.
- **Concurrency**: executors, futures, thread factories, barriers, locks and atomic variables.
- **Problem solving**: Codewars katas of different difficulty levels.

## Status

This repository is a work in progress. New katas and exercises are added over time, and existing solutions may be revised.
