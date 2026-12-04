# Travelling Salesman Problem

A Java command-line program that uses a genetic algorithm to search for a short round trip through a set of cities. Each candidate route visits every input city once and returns to its starting city. The included sample contains 48 cities.

## Build and run

Install a JDK with `java` and `javac` on your PATH. The source compiles with Java 8 compatibility and uses only the Java standard library. Run these commands from the repository root:

```sh
javac -d out src/City.java src/GA.java src/Population.java src/Tour.java src/TourManager.java src/TSP_GA.java
java -cp out TSP_GA
```

The default run loads [src/test1tsp.txt](src/test1tsp.txt). To use another dataset, pass one file path:

```sh
java -cp out TSP_GA "data/my-cities.txt"
```

The program prints the shortest distance in the randomly generated initial population, the shortest distance after evolution, the final route as a sequence of city IDs, and elapsed times in milliseconds. The repeated first ID at the end of the route marks the return leg. In one sample run, the distance went from **131,898** to **57,391**. Distances and routes vary across runs.

## Input format

Use a plain-text file with one city per line. Each city consists of three whitespace-separated integers in the order `id x y`. Use unique IDs so the printed route identifies each city clearly. Supply at least two cities. The reader expects coordinate triples directly, with no header or footer.

```text
1 0 0
2 10 0
3 10 10
4 0 10
```

## How the search works

1. **Initialize.** Create 50 candidate tours by shuffling the city order.
2. **Score.** Calculate each closed tour's distance, including the leg from the last city back to the first. Fitness is the reciprocal of distance, so shorter tours rank higher.
3. **Select and cross.** Pick each parent as the best of five randomly sampled tours. Build a child by copying positions from one parent, then filling open positions with unused cities in the other parent's order.
4. **Mutate and preserve.** For each position in a non-elite tour, apply a 1.5% chance of swapping its city with a randomly selected position. Carry the best tour into the next generation without mutation.
5. **Report.** Print the best route after 101 evolution steps, consisting of one initial step and 100 loop iterations.

Population size and evolution steps are defined in [TSP_GA.java](src/TSP_GA.java). Tournament size, mutation rate, and elitism are configured in [GA.java](src/GA.java).

## Source layout

| File | Role |
| --- | --- |
| [TSP_GA.java](src/TSP_GA.java) | Reads the coordinate file, runs the search, and prints results. |
| [City.java](src/City.java) | Stores a city ID and coordinates and calculates Euclidean leg distance. |
| [Tour.java](src/Tour.java) | Stores an ordered route, calculates its closed-loop distance and fitness, and formats the city sequence. |
| [TourManager.java](src/TourManager.java) | Holds the cities used to construct tours. |
| [Population.java](src/Population.java) | Holds candidate tours and selects the fittest. |
| [GA.java](src/GA.java) | Implements tournament selection, crossover, swap mutation, and elitism. |

## Implementation notes

- The genetic algorithm is a randomized heuristic. It reports the best tour it found in that run, with no guarantee of a global optimum.
- Each leg starts as a Euclidean distance. The integer accumulator truncates fractional distances as each leg is added, and both scoring and reporting use that integer total.
- The sample parser reads integer triples. Files with TSPLIB metadata need to be converted to this three-column format first.
